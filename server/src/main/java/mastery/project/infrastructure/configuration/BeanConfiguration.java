package mastery.project.infrastructure.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import mastery.project.application.port.out.GameRepository;
import mastery.project.application.port.out.TowerFactory;
import mastery.project.application.usecase.PlaceTowerUseCase;
import mastery.project.application.usecase.StartGameUseCase;

@Configuration
public class BeanConfiguration {
    
    @Bean
    public PlaceTowerUseCase placeTowerUseCase(GameRepository repo, TowerFactory factory) {
        return new PlaceTowerUseCase(repo, factory);
    }

    @Bean
    public StartGameUseCase startGameUseCase(GameRepository repo) {
        return new StartGameUseCase(repo);
    }
}
