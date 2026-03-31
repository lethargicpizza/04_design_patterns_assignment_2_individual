package se.dsve.shop;

import se.dsve.character.Player;
import se.dsve.utils.InputHandler;

import java.util.List;

/**
 * Reviderad klass, för att inte hårdkoda Shop-menyn, nu är den helt och hållet baserad på Enchantment
 */
public class Shop {
    // I den här listen lägger vi upp meny-alternativen (som är lagrade som klasser)
    private static final List<ShopCommand> commands = List.of(
            new UpgradeWeaponCommand(),
            new RestoreHealthCommand(),
            new BuySpecialAttackCommand(),
            new BuyFireEnchantmentCommand(),
            new BuyPoisonEnchantmentCommand(),
            new BuySharpnessEnchantmentCommand()
    );

    private static void ui(Player player) {
        System.out.println("\nThe Shopper");
        System.out.println(player.getName() + " have: " + player.getGoldAmount() + " gold.");
        System.out.println();

        for (int i = 0; i<commands.size(); i++) {
            ShopCommand cmd = commands.get(i);
            System.out.println("[" + (i+1) + "] - " + cmd.getDescription() + " - " + cmd.getCost() + " gold");
        }
        System.out.println("[0] - \uD83D\uDD19 Return to main menu");
    }

    public static void menu(Player player) {
        ShopService shopService = new ShopService();
        int choice = -1;
        while (choice != 0) {
            ui(player);
            choice = InputHandler.getInt(0, commands.size());

            if (choice == 0) {
                System.out.println("Returning to main menu");
                return;
            }

            // Dessa kodrader ersätter switch-satsen, alla menyalternativ är ett ShopCommand så execute duger alltid!
            ShopCommand command = commands.get(choice-1);
            shopService.executeCommand(player, command);
        }
    }
}
