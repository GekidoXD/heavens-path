package model;

/**
 * Minimal generic Effect definition.
 * hpModifier is applied to a character's HP each tick.
 * Negative = damage (e.g. Poison), Positive = heal.
 */
public class Effect {

    private String name;
    private int hpModifier;
    private int duration;

    public Effect() {
    }

    public Effect(String name, int hpModifier, int duration) {
        this.name = name;
        this.hpModifier = hpModifier;
        this.duration = duration;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHpModifier() {
        return hpModifier;
    }

    public void setHpModifier(int hpModifier) {
        this.hpModifier = hpModifier;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }
}
