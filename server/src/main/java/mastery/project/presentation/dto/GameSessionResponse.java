package mastery.project.presentation.dto;

import java.util.List;
import java.util.UUID;

import mastery.project.domain.valueobject.Coordinates;


public record GameSessionResponse(
    UUID id,
    int health,
    int golds,
    List<TowerResponse> towers,
    List<EnemyResponse> enemies,
    List<Coordinates> waypoints
) {}
