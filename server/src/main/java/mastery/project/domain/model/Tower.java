package mastery.project.domain.model;

import mastery.project.domain.valueobject.Coordinates;

public class Tower {
    private int id;
    private int health;    
    private int damage;
    private double range;
    private double reloadSpeed;
    private String name;
    private int gold;
    private String skin;

    public Tower(int health, int damage, double range, double reloadSpeed, String name, int gold, String skin, Coordinates position) {
        this.health = health;
        this.damage = damage;
        this.range = range;
        this.reloadSpeed = reloadSpeed;
        this.name = name;
        this.gold = gold;
        this.skin = skin;
        this.coordinates = position;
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
