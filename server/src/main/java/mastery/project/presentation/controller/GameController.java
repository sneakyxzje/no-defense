package mastery.project.presentation.controller;

import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import mastery.project.application.usecase.GetGameStateUseCase;
import mastery.project.application.usecase.PlaceTowerUseCase;
import mastery.project.application.usecase.StartGameUseCase;
import mastery.project.domain.model.GameSession;
import mastery.project.domain.model.Tower;
import mastery.project.presentation.dto.EnemyResponse;
import mastery.project.presentation.dto.GameSessionResponse;
import mastery.project.presentation.dto.PlaceTowerRequest;
import mastery.project.presentation.dto.TowerResponse;

@RestController
@RequestMapping("/api/v1/games")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class GameController {
    
    private final PlaceTowerUseCase placeTowerUseCase;
    private final StartGameUseCase startGameUseCase;
    private final GetGameStateUseCase gameStateUseCase;
    @PostMapping("/{gameId}/towers")
    public ResponseEntity<?> placeTower(@PathVariable UUID gameId, @RequestBody PlaceTowerRequest request) {
        System.out.println("Looking for game with ID: " + gameId);
        Tower tower = placeTowerUseCase.placeTower(gameId, request.type(), request.x(), request.y());
        return ResponseEntity.ok(tower);
    } 

   @PostMapping
   public ResponseEntity<Map<String, UUID>> startGame() {
        UUID id = startGameUseCase.startGame();
        return ResponseEntity.ok(Map.of("id",id));
   } 

   @GetMapping("/{gameId}")
   public ResponseEntity<GameSessionResponse> getGameState(@PathVariable UUID gameId) {
        GameSession session = gameStateUseCase.execute(gameId);
        List<TowerResponse> towerResp = session.getTowers().stream()
        .map(t -> new TowerResponse(t.getId(), t.getTargetId(), t.getType(), t.getRange(), t.getCoordinates()))
        .toList();
        List<EnemyResponse> enemyResp = session.getEnemies().stream().map(e -> new EnemyResponse(e.getId(), e.getHealth(), e.getSpeed(), e.getGoldReceived(), e.getPosition())).toList();
        GameSessionResponse response = new GameSessionResponse(
            session.getId(),
            session.getPlayer().getHealth(),
            session.getPlayer().getGold(),
            towerResp,
            enemyResp,
            session.getMap().getWaypoints()    
        );
    return ResponseEntity.ok(response);
   }
}
