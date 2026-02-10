package mastery.project.domain.model;

import java.util.UUID;

import mastery.project.domain.valueobject.Coordinates;

public class Tower {
    private UUID id;
    private String type;
    private int health;    
    private int damage;
    private double range;
    private double reloadSpeed;
    private String name;
    private int gold;
    private String skin;
    private long lastAttackTime;
    private UUID targetId;
    public Tower(UUID id,String type, int health, int damage, double range, double reloadSpeed, String name, int gold, String skin, Coordinates position, long lastAttackTime) {
        this.id = id;
        this.type = type;
        this.health = health;
        this.damage = damage;
        this.range = range;
        this.reloadSpeed = reloadSpeed;
        this.name = name;
        this.gold = gold;
        this.skin = skin;
        this.coordinates = position;
        this.lastAttackTime = lastAttackTime;
    }

    public UUID getTargetId() {
        return this.targetId;
    }

    public String getType() {
        return this.type;
    }
    public void setTargetId(UUID targetId) {
        this.targetId = targetId;
    }
    public UUID getId() {
        return this.id;
    }
    public void setId(UUID id) {
        this.id = id;
    }
    public int getHealth() {
        return this.health;
    }

    public long getLastAttackTime() {
        return this.lastAttackTime;
    }

    public void setLastAttackTime(long lastAttackTime) {
        this.lastAttackTime = lastAttackTime;
    }

    public double getReloadSpeed() {
        return this.reloadSpeed;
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

    public double getRange() {
        return this.range;
    }
    public void setRange(double range) {
        this.range = range;
    }

    public String getName() {
        return this.name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public int getGold() {
        return this.gold;
    }
    public void setGold(int gold) {
        this.gold = gold;
    }

    public String getSkin() {
        return this.skin;
    }
    public void setSkin(String skin) {
        this.skin = skin;
    }

    public Coordinates getCoordinates() {
        return this.coordinates;
    }
    public void setCoordinates(Coordinates coordinates) {
        this.coordinates = coordinates;
    }
    Coordinates coordinates;

    public boolean isEnemyWithinRange(Coordinates enemyPosition) {
        double distance = this.coordinates.distanceTo(enemyPosition);
        return distance <= this.range;
    }
}
