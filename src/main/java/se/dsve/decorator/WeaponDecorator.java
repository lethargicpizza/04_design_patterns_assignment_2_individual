package se.dsve.decorator;

import se.dsve.character.WeaponComponent;

public abstract class WeaponDecorator implements WeaponComponent {

    protected final WeaponComponent weapon;

    public WeaponDecorator(WeaponComponent weapon) {
        this.weapon = weapon;
    }

    @Override
    public int getDamage() {
        return weapon.getDamage();
    }

    @Override
    public String getName() {
        return weapon.getName();
    }
}

