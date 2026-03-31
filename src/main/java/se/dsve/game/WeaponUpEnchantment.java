package se.dsve.game;

import se.dsve.character.WeaponComponent;

/**
 * Ny klass, ökar vapnets damage med 5
 */
public class WeaponUpEnchantment implements WeaponComponent {
    private final WeaponComponent base;

    public WeaponUpEnchantment(WeaponComponent base) {
        this.base = base;
    }

    @Override
    public String getName() {
        return base.getName();
    }

    @Override
    public int getDamage() {
        return base.getDamage() + 5;
    }
}
