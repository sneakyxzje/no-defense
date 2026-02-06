package mastery.project.application.usecase;

import java.util.UUID;

import mastery.project.application.port.out.GameRepository;
import mastery.project.application.port.out.TowerFactory;
import mastery.project.domain.model.GameSession;
import mastery.project.domain.model.Tower;

public class PlaceTowerUseCase {
    private final GameRepository gameRepository;
    private final TowerFactory towerFactory;
    public PlaceTowerUseCase(GameRepository gameRepository, TowerFactory towerFactory) {
        this.gameRepository = gameRepository;
        this.towerFactory = towerFactory;
    }
    public GameRepository getGameRepository() {
        return this.gameRepository;
    }

    public void placeTower(UUID id,String towerType, int x, int y) {
        GameSession game = gameRepository.loadGame(id);
        if(gameRepository.loadGame(id) == null) {
            return;
        }

        if(!game.getMap().isCellEmpty(x, y)) {
            return;
        }
        Tower newTower = towerFactory.createTower(towerType, x, y);
        int cost = newTower.getGold();
        if(!game.getPlayer().canAfford(cost)) {
            return;
        }
        game.getPlayer().spendGold(cost);
        game.getMap().placeTower(newTower, x, y);
        gameRepository.save(game);
    }
}
