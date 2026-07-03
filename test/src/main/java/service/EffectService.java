package service;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import model.CharacterEffect;
import model.Effect;

/**
 * Minimal Effect service.
 * - adds effects to a character (in-memory list)
 * - ticks effects (reduces duration, removes expired)
 * - applies simple HP modification per tick
 */
public class EffectService {

    private final List<CharacterEffect> activeEffects = new ArrayList<>();

    /** Attach an effect to the character. */
    public void addEffect(Effect effect) {
        activeEffects.add(new CharacterEffect(effect));
    }

    public List<CharacterEffect> getActiveEffects() {
        return activeEffects;
    }

    /**
     * Advance one tick: apply each active effect's HP modifier,
     * reduce its remaining duration, and remove expired effects.
     *
     * @param currentHp HP before the tick
     * @return HP after applying all active effects for this tick
     */
    public int tick(int currentHp) {
        int hp = currentHp;

        Iterator<CharacterEffect> it = activeEffects.iterator();
        while (it.hasNext()) {
            CharacterEffect active = it.next();

            hp += active.getEffect().getHpModifier();
            active.setRemainingDuration(active.getRemainingDuration() - 1);

            if (active.isExpired()) {
                it.remove();
            }
        }

        return hp;
    }
}
