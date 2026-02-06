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

    public GameMap getMap(GameMap map) {
        return this.map = map;
    }

    public Player getPlayer(Player player){
        return this.player = player;
    }

    public Tower getTower(Tower tower) {
        return this.tower = tower;
    }
}
