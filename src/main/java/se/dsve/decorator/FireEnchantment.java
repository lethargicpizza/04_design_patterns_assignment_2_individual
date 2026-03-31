package se.dsve.decorator;

import se.dsve.character.WeaponComponent;

/**
 * Ny klass, FireEnchantment, ger vapen +5 damage
 */
    public class FireEnchantment extends WeaponDecorator {
        private final int FIRE_DAMAGE = 5;

        public FireEnchantment(WeaponComponent weapon) {
            super(weapon);
        }

        @Override
        public int getDamage() {
            return super.getDamage() + FIRE_DAMAGE;
        }

        @Override
        public String getName() {
            return super.getName() + " + Fire";
        }
    }