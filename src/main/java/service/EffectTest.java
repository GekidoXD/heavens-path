package service;

import model.Effect;

/**
 * Simple manual test flow for the minimal Effect system.
 * Applies a "Poison" effect and reduces HP over time.
 */
public class EffectTest {

    public static void main(String[] args) {

        EffectService effectService = new EffectService();

        int hp = 100;

        // Poison: -5 HP per tick for 3 ticks.
        Effect poison = new Effect("Poison", -5, 3);
        effectService.addEffect(poison);

        System.out.println("Starting HP: " + hp);

        int turn = 1;
        while (!effectService.getActiveEffects().isEmpty()) {
            hp = effectService.tick(hp);
            System.out.println("Turn " + turn + " -> HP: " + hp
                    + " | active effects: " + effectService.getActiveEffects().size());
            turn++;
        }

        System.out.println("Final HP: " + hp);
    }
}
