package mastery.project.presentation.controller;

import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import mastery.project.application.usecase.PlaceTowerUseCase;
import mastery.project.application.usecase.StartGameUseCase;
import mastery.project.presentation.dto.PlaceTowerRequest;

@RestController
@RequestMapping("/api/v1/games")
@RequiredArgsConstructor
public class GameController {
    
    private final PlaceTowerUseCase placeTowerUseCase;
    private final StartGameUseCase startGameUseCase;
    @PostMapping("/{gameId}/towers")
    public ResponseEntity<?> placeTower(@PathVariable UUID gameId, @RequestBody PlaceTowerRequest request) {
        placeTowerUseCase.placeTower(gameId, request.type(), request.x(), request.y());
        return ResponseEntity.ok().body("Success");
    } 

   @PostMapping
   public ResponseEntity<?> startGame() {
        startGameUseCase.startGame();
        return ResponseEntity.ok().body("Started");
   } 
}
