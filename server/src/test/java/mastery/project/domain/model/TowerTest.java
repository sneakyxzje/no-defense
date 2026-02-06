package mastery.project.domain.model;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import mastery.project.domain.valueobject.Coordinates;

class TowerTest {
    
    @Test
    void shouldReturnTrue_WhenEnemyIsWithinRange() {
        
        Coordinates towerPos = new Coordinates(0, 0);
        Tower tower = new Tower(100, 100, 5.0, 1.0, "Tower 1", 50, "Skin", towerPos);
        tower.setCoordinates(towerPos);

        Coordinates enemyPos = new Coordinates(3,4);

        boolean result = tower.isEnemyWithinRange(enemyPos);

        System.out.println("Enemy at distance 5 should be within range: " + result);
        assertTrue(result, "Enemy at distance 5 should be within range 5");
    }
}
