package mastery.project.application.usecase;

import java.util.List;

import mastery.project.application.port.out.GameRepository;
import mastery.project.domain.model.Enemy;
import mastery.project.domain.model.GameSession;
import mastery.project.domain.model.Tower;

public class UpdateGameStateUseCase {
    private final GameRepository gameRepository;
    public UpdateGameStateUseCase(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    public void execute() {
        List<GameSession> allGames = gameRepository.findAll();

        for(GameSession session : allGames) {
            for(Enemy e : session.getEnemies()) {
                e.move();
                if(e.getHealth() <= 0) {
                    session.getPlayer().earnGold(e.getGoldReceived());
                }
            }

            for(Tower t : session.getTowers()) {
                Enemy target = null;
                for(Enemy e : session.getEnemies()) {
                    if(t.isEnemyWithinRange(e.getPosition())) {
                        target = e;
                        break;
                    }
                }
                t.setTargetId(target != null ? target.getId() : null);
                if(target!= null) {
                     long now = System.currentTimeMillis();
                     if(now - t.getLastAttackTime() >= t.getReloadSpeed() * 1000) {
                         target.setHealth(target.getHealth() - t.getDamage());
                         t.setLastAttackTime(now);
                     }
                 }
            }
            session.getEnemies().removeIf(e -> e.getHealth() <= 0);
            gameRepository.save(session);
        }
    }
}
