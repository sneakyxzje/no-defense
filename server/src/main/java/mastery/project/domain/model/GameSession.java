package mastery.project.domain.model;

import java.util.UUID;

public class GameSession {
    private UUID id;
    private GameMap map;
    private Player player;
    private Tower tower;

    public GameSession(GameMap map, Player player, Tower tower) {
        this.map = map;
        this.player = player;
        this.tower = tower;
    }

    public GameMap getMap() {
        return this.map;
    }

    public Player getPlayer(){
        return this.player;
    }

    public Tower getTower(Tower tower) {
        return this.tower = tower;
    }
}
