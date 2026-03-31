package se.dsve.shop;

import se.dsve.character.Player;

/**
 * Aktiverar Special Attack för ett visst antal guld
 */
public class BuySpecialAttackCommand implements ShopCommand {
    private static final int buySpecialAttackCommand = 200;

    @Override
    public String getDescription() {
        return "⤴\uFE0F Activate Special Attack (+25% attack)";
    }

    @Override
    public boolean canExecute(Player player) {
        return player.getGoldAmount() >= buySpecialAttackCommand;
    }

    @Override
    public int getCost() {
        return buySpecialAttackCommand;
    }

    @Override
    public void execute(Player player) {
        player.unlockSpecialAttack();
        System.out.println("✅ Special Attack activated!");
    }
}
