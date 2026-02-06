package mastery.project.application.port.out;

import java.util.UUID;

import mastery.project.domain.model.GameSession;

public interface GameRepository {
    GameSession loadGame(UUID id);
    void save(GameSession game);
}
