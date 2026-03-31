package se.dsve.decorator;

import se.dsve.character.WeaponComponent;

/**
 * Ny klass, PoisionEnchantment, ger vapen +10 damage
 */
public class PoisonEnchantment extends WeaponDecorator {
    private final int POISON_DAMAGE = 10;

    public PoisonEnchantment(WeaponComponent weapon) {
        super(weapon);
    }

    @Override
    public int getDamage() {
        return super.getDamage() + POISON_DAMAGE;
    }

    @Override
    public String getName() {
        return super.getName() + " + Poison";
    }
}
