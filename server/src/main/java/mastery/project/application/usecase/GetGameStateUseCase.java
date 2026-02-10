package mastery.project.application.usecase;

import java.util.UUID;

import mastery.project.application.port.out.GameRepository;
import mastery.project.domain.model.GameSession;

public class GetGameStateUseCase {
   private final GameRepository gameRepository;
   
   public GetGameStateUseCase(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
   }

   public GameSession execute(UUID gameId) {
        return gameRepository.loadGame(gameId);
   }
}
