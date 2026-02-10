package mastery.project.domain.model;

import java.util.List;
import java.util.UUID;

public class GameSession {
    private UUID id;
    private GameMap map;
    private Player player;
    private List<Tower> towers;
    private List<Enemy> enemies;

    public GameSession(UUID id, GameMap map, Player player, List<Tower> towers, List<Enemy> enemies) {
        this.id = id; 
        this.map = map;
        this.player = player;
        this.towers = towers;
        this.enemies = enemies;
    }

    public GameMap getMap() {
        return this.map;
    }
    public UUID getId() {
        return this.id;
    }
    public Player getPlayer(){
        return this.player;
    }

    public List<Tower> getTowers() {
        return this.towers;
    } 

    public void setTowers(List<Tower> towers) {
        this.towers = towers;
    }   

    public List<Enemy> getEnemies() {
        return this.enemies;
    }

    public void setEnemies(List<Enemy> enemies) {
        this.enemies = enemies;
    }

}
