package model;

/**
 * A temporary active Effect currently attached to a character.
 * Wraps an Effect definition with its own remaining duration.
 */
public class CharacterEffect {

    private Effect effect;
    private int remainingDuration;

    public CharacterEffect() {
    }

    public CharacterEffect(Effect effect) {
        this.effect = effect;
        this.remainingDuration = effect.getDuration();
    }

    public Effect getEffect() {
        return effect;
    }

    public void setEffect(Effect effect) {
        this.effect = effect;
    }

    public int getRemainingDuration() {
        return remainingDuration;
    }

    public void setRemainingDuration(int remainingDuration) {
        this.remainingDuration = remainingDuration;
    }

    public boolean isExpired() {
        return remainingDuration <= 0;
    }
}
