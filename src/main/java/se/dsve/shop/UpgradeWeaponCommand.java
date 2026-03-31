package se.dsve.shop;

import se.dsve.character.Player;

/**
 * Uppgraderar vapen för ett visst antal guld
 */
public class UpgradeWeaponCommand implements ShopCommand {
    private static final int weaponUpgradeCost = 75;

    @Override
    public String getDescription() {
        return "⚔\uFE0F Weapon +10% Damage";
    }

    @Override
    public int getCost() {
        return weaponUpgradeCost;
    }

    @Override
    public boolean canExecute(Player player) {
        return player.getGoldAmount() >= weaponUpgradeCost;
    }

    @Override
    public void execute(Player player) {
        player.setWeapon(new ShopUpgradeEnchantment(player.getWeapon()));
        System.out.println("✅ Weapon Upgraded!");
    }
}
