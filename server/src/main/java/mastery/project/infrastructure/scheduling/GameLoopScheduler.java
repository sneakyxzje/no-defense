package mastery.project.infrastructure.scheduling;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import mastery.project.application.usecase.UpdateGameStateUseCase;

@Component
public class GameLoopScheduler {
    private final UpdateGameStateUseCase updateGameStateUseCase;

    public GameLoopScheduler(UpdateGameStateUseCase updateGameStateUseCase) {
        this.updateGameStateUseCase = updateGameStateUseCase;
    }



    @Scheduled(fixedRate = 100)
    public void tick() {
        this.updateGameStateUseCase.execute();
    }
}
