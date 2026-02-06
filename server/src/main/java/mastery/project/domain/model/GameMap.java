package mastery.project.domain.model;

import mastery.project.domain.valueobject.Coordinates;

public class GameMap {
    private Tower[][] towers = new Tower[20][15];
    
    public GameMap(Tower[][] tower) {
        this.towers = tower;
    }

    public boolean isCellEmpty(int x, int y) {
        return ( x>= 0 && x < 20) && (y >= 0 && y < 15) && this.towers[x][y] == null;
    }

    public void placeTower(Tower tower, int x, int y) {
        if(isCellEmpty(x, y)) {
            Coordinates coordinates = new Coordinates(x, y);
            tower.setCoordinates(coordinates);
            this.towers[x][y] = tower;
        } else {
            throw new IllegalArgumentException("Cell is not empty or out of bounds");
        }
    }
}
