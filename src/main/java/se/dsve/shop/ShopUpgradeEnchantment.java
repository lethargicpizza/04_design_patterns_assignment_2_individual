package se.dsve.shop;

import se.dsve.character.WeaponComponent;

/**
 * Visar information om vapenuppgradering, används för att uppgradera vapen
 */
public class ShopUpgradeEnchantment implements WeaponComponent {
    private final WeaponComponent base;

    public ShopUpgradeEnchantment(WeaponComponent base) {
        this.base = base;
    }

    @Override
    public String getName() {
        return base.getName() + " + Shop Upgrade";
    }

    @Override
    public int getDamage() {
        return base.getDamage() + Math.round(base.getDamage() * 0.1f);
    }
}
