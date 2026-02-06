package mastery.project.application.usecase;

import java.util.UUID;

import mastery.project.application.port.out.GameRepository;
import mastery.project.domain.model.GameMap;
import mastery.project.domain.model.GameSession;
import mastery.project.domain.model.Player;
import mastery.project.domain.model.Tower;

public class StartGameUseCase {

    private final GameRepository gameRepository;

    public StartGameUseCase(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }
    public UUID startGame() {
        UUID id = UUID.randomUUID();
        GameMap map = new GameMap(new Tower[20][15]);
        Player player = new Player(500, 20);
        GameSession gameSession = new GameSession(id, map, player, null);
        gameRepository.save(gameSession);
        System.out.println(id);
        return id;
    }
}
