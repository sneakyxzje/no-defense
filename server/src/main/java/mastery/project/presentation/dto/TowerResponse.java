package mastery.project.presentation.dto;

import java.util.UUID;

import mastery.project.domain.valueobject.Coordinates;

public record TowerResponse(
    UUID id,
    UUID targetId,
    String type,
    double range,
    Coordinates coordinates
) {
    
}
