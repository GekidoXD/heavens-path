package model;

/**
 * Simple monster for combat.
 * Stored in session, not database.
 */
public class Monster {

    private String name;
    private int maxHp;
    private int currentHp;

    public Monster() {
    }

    public Monster(String name, int maxHp) {
        this.name = name;
        this.maxHp = maxHp;
        this.currentHp = maxHp;
    }

    public void reset() {
        this.currentHp = this.maxHp;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public void setMaxHp(int maxHp) {
        this.maxHp = maxHp;
    }

    public int getCurrentHp() {
        return currentHp;
    }

    public void setCurrentHp(int currentHp) {
        this.currentHp = currentHp;
    }

    public boolean isAlive() {
        return currentHp > 0;
    }
}
