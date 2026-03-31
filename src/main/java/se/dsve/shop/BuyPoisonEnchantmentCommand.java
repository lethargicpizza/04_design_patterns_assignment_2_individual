package se.dsve.shop;

import se.dsve.character.Player;
import se.dsve.decorator.PoisonEnchantment;

/**
 * Köper Poison-uppgradering för ett visst antal guld
 */
public class BuyPoisonEnchantmentCommand implements ShopCommand {

    private static final int cost = 25;

    @Override
    public String getDescription() {
        return "☠ Poison Enchantment (+10 damage)";
    }

    @Override
    public int getCost() {
        return cost;
    }

    @Override
    public boolean canExecute(Player p) {
        return p.getGoldAmount() >= cost;
    }

    @Override
    public void execute(Player player) {
        player.setWeapon(new PoisonEnchantment(player.getWeapon()));
        System.out.println("✅ You bought Poison Enchantment!");
    }
}