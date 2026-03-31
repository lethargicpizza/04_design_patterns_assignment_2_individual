package se.dsve.shop;

import se.dsve.character.Player;

/**
 * Refaktorering av Shop, exekverar ShopCommand-kommandon
 */
public class ShopService {
    public void executeCommand(Player player, ShopCommand command) {
        if (!player.canAfford(command.getCost())) {
            System.out.println("\uD83D\uDEAB Not enough gold!");
            return;
        }

        player.withDrawGold(command.getCost());
        command.execute(player);
    }
}
