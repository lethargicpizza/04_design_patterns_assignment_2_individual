package se.dsve.shop;

import se.dsve.character.Player;

/**
 * Återställer Health för ett visst antal guld
 */
public class RestoreHealthCommand implements ShopCommand {
    private static final int hpRestoreCost = 100;

    @Override
    public String getDescription() {
        return "❤ Restore 100% Health";
    }

    @Override
    public boolean canExecute(Player player) {
        return player.getGoldAmount() >= hpRestoreCost;
    }

    @Override
    public int getCost() {
        return hpRestoreCost;
    }

    @Override
    public void execute(Player player) {
        player.restoreHp();
        System.out.println("✅ Health Restored!");

    }
}
