package se.dsve.shop;

import se.dsve.character.Player;
import se.dsve.decorator.FireEnchantment;
import se.dsve.decorator.SharpnessEnchantment;

/**
 * Köper Fire-uppgradering för ett visst antal guld
 */
public class BuyFireEnchantmentCommand implements ShopCommand {

    private static final int cost = 20;

    @Override
    public String getDescription() {
        return "\uD83D\uDD25 Fire Enchantment (+5 damage)";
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
        player.setWeapon(new FireEnchantment(player.getWeapon()));
        System.out.println("✅ You bought Fire Enchantment!");
    }
}


