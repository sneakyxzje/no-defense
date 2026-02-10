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

    public Tower placeTower(UUID id,String towerType, int x, int y) {
        GameSession game = gameRepository.loadGame(id);
        if(game == null) {
            throw new IllegalArgumentException("Game does not exists");
        }

        if(!game.getMap().isCellEmpty(x, y)) {
            throw new IllegalArgumentException("Cell is not empty");
        }
        Tower newTower = towerFactory.createTower(towerType, x, y);
        int cost = newTower.getGold();
        if(!game.getPlayer().canAfford(cost)) {
           throw new IllegalArgumentException("Player can't afford"); 
        }
        game.getPlayer().spendGold(cost);
        game.getMap().placeTower(newTower, x, y);
        game.getTowers().add(newTower); 
        gameRepository.save(game);
        return newTower;
    }
}
