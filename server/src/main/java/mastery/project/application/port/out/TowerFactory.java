package mastery.project.application.port.out;

import mastery.project.domain.model.Tower;

public interface TowerFactory {
    Tower createTower(String type, int x, int y);
} 
