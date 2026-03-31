package se.dsve.shop;

import se.dsve.character.Player;
import se.dsve.decorator.SharpnessEnchantment;

/**
 * Köper Sharpness-uppgradering för ett visst antal guld
 */
public class BuySharpnessEnchantmentCommand implements ShopCommand {

    private static final int cost = 30;

    @Override
    public String getDescription() {
        return "\uD83D\uDD31 Sharpness Enchantment (+15 damage)";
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
        player.setWeapon(new SharpnessEnchantment(player.getWeapon()));
        System.out.println("✅ You bought Sharpness Enchantment!");

    }
}
