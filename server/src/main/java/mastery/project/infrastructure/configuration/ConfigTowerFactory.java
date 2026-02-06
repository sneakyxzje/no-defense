package mastery.project.infrastructure.configuration;

import org.springframework.stereotype.Component;

import mastery.project.application.port.out.TowerFactory;
import mastery.project.domain.model.Tower;
import mastery.project.domain.valueobject.Coordinates;

@Component
public class ConfigTowerFactory implements TowerFactory {
    public Tower createTower(String type, int x, int y) {
        Coordinates position = new Coordinates(x, y);
        switch(type.toLowerCase()) {
            case "fire":
                return new Tower(100, 20, 5.0, 1.0, "Fire Tower", 100, "red_skin", position);
            case "water":
                return new Tower(100, 20, 15.0, 1.0, "water_tower", 90, "water_skin", position);
                default:
                    throw new IllegalArgumentException("Unknown tower type");
        }
    }
}
