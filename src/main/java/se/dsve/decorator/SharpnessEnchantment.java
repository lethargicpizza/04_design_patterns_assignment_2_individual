package se.dsve.decorator;

import se.dsve.character.WeaponComponent;

/**
 * Ny klass, SharpnessEnchantment, ger vapen +15 damage
 */
public class SharpnessEnchantment extends WeaponDecorator {
    private final int SHARPNESS_DAMAGE = 15;

    public SharpnessEnchantment(WeaponComponent weapon) {
        super(weapon);
    }

    @Override
    public int getDamage() {
        return super.getDamage() + SHARPNESS_DAMAGE;
    }

    @Override
    public String getName() {
        return super.getName() + " + Sharpness";
    }
}
