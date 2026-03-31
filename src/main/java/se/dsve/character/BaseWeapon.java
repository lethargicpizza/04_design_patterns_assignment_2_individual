package se.dsve.character;

public class BaseWeapon implements WeaponComponent {
    private final String name;
    private final int damage;

    public BaseWeapon(String name, int damage) {
        this.name = name;
        this.damage = damage;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getDamage() {
        return damage;
    }
}
