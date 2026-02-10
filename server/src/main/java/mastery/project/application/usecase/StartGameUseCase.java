package mastery.project.application.usecase;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import mastery.project.application.port.out.GameRepository;
import mastery.project.domain.model.Enemy;
import mastery.project.domain.model.GameMap;
import mastery.project.domain.model.GameSession;
import mastery.project.domain.model.Player;
import mastery.project.domain.model.Tower;
import mastery.project.domain.valueobject.Coordinates;

public class StartGameUseCase {

    private final GameRepository gameRepository;

    public StartGameUseCase(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
            System.out.println("StartGameUseCase Repository Instance: " + System.identityHashCode(gameRepository));
    }
    public UUID startGame() {
        UUID id = UUID.randomUUID();
        List<Coordinates> waypoints = List.of(
            new Coordinates(0, 7),                
            new Coordinates(5, 7),    
            new Coordinates(5, 10),   
            new Coordinates(10, 10),  
            new Coordinates(10, 5),   
            new Coordinates(19, 5)    
        );
        GameMap map = new GameMap(new Tower[20][15], waypoints);
        Player player = new Player(500, 20);
        GameSession gameSession = new GameSession(id, map, player, new ArrayList<>(), new ArrayList<>());
        Enemy testEnemy = new Enemy(UUID.randomUUID(), 100, 10, 0.05, 50, map, waypoints.get(0), 1);
        gameSession.getEnemies().add(testEnemy);
        gameRepository.save(gameSession);
        System.out.println(id);
        return id;
    }
}
