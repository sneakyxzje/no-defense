package mastery.project.presentation.dto;

import java.util.UUID;
import mastery.project.domain.valueobject.Coordinates;

public record EnemyResponse(
    UUID id,
    int health,
    double speed,
   int gold, 
    Coordinates position
) {}
