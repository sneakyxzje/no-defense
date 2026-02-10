package mastery.project.domain.model;

import java.util.UUID;

import mastery.project.domain.valueobject.Coordinates;

public class Enemy {
    private UUID id;
    private int health = 100;
    private int damage;
    private double speed;
    private int goldReceived = 50;
    private GameMap gameMap;
    private Coordinates position;
    private int currentWaypointIndex = 0;
    public Enemy(UUID id, int health, int damage, double speed, int goldReceived, GameMap gameMap, Coordinates position, int currentWaypointIndex) {
        this.id = id;
        this.health = health;
        this.damage = damage;
        this.speed = speed;
        this.goldReceived = goldReceived;
        this.gameMap = gameMap;
        this.position = position;
        this.currentWaypointIndex = currentWaypointIndex;
    }

    public UUID getId() {
        return this.id;
    }

    public int getHealth() {
        return this.health;
    }
    
    public void setHealth(int health) {
        this.health = health;
    }

    public int getDamage() {
        return this.damage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public double getSpeed() {
        return this.speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public int getGoldReceived() {
        return this.goldReceived;
    }

    public void setGoldReceived(int goldReceived) {
        this.goldReceived = goldReceived;
    }

    public GameMap getGameMap() {
        return this.gameMap;
    }

    public Coordinates getPosition() {
        return this.position;
    }

    public Enemy addEnemy(Enemy e) {
        Enemy enemy = new Enemy(e.id, e.health, e.damage, e.speed, e.goldReceived, e.gameMap, e.position, e.currentWaypointIndex);
        return enemy;
    }

    public void move() {
        if (currentWaypointIndex >= gameMap.getWaypoints().size()) {
            System.out.println("Enemy reached the end of the map!");
            return; 
        }
        Coordinates targetCoordinates = gameMap.getWaypoints().get(currentWaypointIndex);
        double distance = this.position.distanceTo(targetCoordinates);
        if(distance <= this.speed) {
            this.position = targetCoordinates;
            this.currentWaypointIndex++;
            return;
        }

        double stepX = ((targetCoordinates.x() - this.position.x()) / distance) * this.speed;
        double stepY = ((targetCoordinates.y() - this.position.y()) / distance) * this.speed;
        this.position = new Coordinates(this.position.x() + stepX, this.position.y() + stepY);
        System.out.println("Enemy moving to: " + this.position);
    }
}
