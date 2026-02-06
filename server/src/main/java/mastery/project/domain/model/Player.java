package mastery.project.domain.model;

public class Player {
    private int gold = 20;
    private int lives = 20;

    public Player(int gold, int lives) {
        this.gold = gold;
        this.lives = lives;
    }

    public int getGold() {
        return this.gold;
    }
    public void earnGold(int amount) {
        this.gold += amount;
    }

    public void spendGold(int amount) {
        if(getGold() < amount) {
            throw new IllegalArgumentException("Not enough gold");
        }
        this.gold = this.gold - amount;
    }

    public boolean canAfford(int cost) {
        return this.gold >= cost;
    }
}
