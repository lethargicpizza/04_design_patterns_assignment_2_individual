package se.dsve.menu;

import se.dsve.character.Player;
import se.dsve.game.Difficulty;
import se.dsve.game.GameEngine;
import se.dsve.shop.Shop;
import se.dsve.utils.InputHandler;

public class Menu {
    private final int MAX_LEVEL = 10;
    private final int EXIT_CHOICE = 0;

    /**
     * Tar fram huvudmenyn, både när programmet startar och när spelaren startar ett nytt spel
     * @param player Spelaren
     * @param gameEngine GameEngine-klassen
     */
    public void start(Player player, GameEngine gameEngine) {
        int choice = -1;   // -1 betyder att inget alternativ är valt (kan inte längre vara 0 eftersom det är EXIT_CHOICE
        while (choice != EXIT_CHOICE) {
            mainChoices();
            choice = InputHandler.getInt(0, 5);
            choiceHandler(choice, player, gameEngine);

            if (player.isDead()) {
                if (!handlePlayAgain(player, gameEngine, "Thanks for playing, sucker!")) {
                    break;
                }
                choice = -1;
            }

            if (player.getLevel() >= MAX_LEVEL) {
                System.out.println("\uD83E\uDD47 Congratulations! You have reached level 10 and have won the game!");
                if (!handlePlayAgain(player, gameEngine, "Thanks for playing, Champ!")) {
                    break;
                }
                choice = -1;
            }
        }
    }

    /**
     * Vill du fortsätta spela?
     * @param player Berörd spelare
     * @param gameEngine GameEngine
     * @param farewellMessage Avskedsmeddelande
     * @return
     */
    private boolean handlePlayAgain(Player player, GameEngine gameEngine, String farewellMessage) {
        System.out.println("Do you want to play again? [y/n]");
        String playAgain = InputHandler.getString();

        if (playAgain.equalsIgnoreCase("y")) {
            gameEngine.resetPlayerStats(player);
            System.out.println("You're back in the game!");
            return true; // fortsätt spelet
        }

        System.out.println(farewellMessage);
        return false; // avsluta spelet
    }

    /**
     * Skriver ut huvudmenyn
     */
    private void mainChoices() {
        System.out.println("[1] - \uD83C\uDFD5\uFE0F Go on adventure");
        System.out.println("[2] - \uD83E\uDDDD\uD83C\uDFFB\u200D\uFE0F Show info about player");
        System.out.println("[3] - \uD83D\uDCB0 Go to the Shop");
        System.out.println("[4] - \uD83D\uDC79 Change difficulty");
        System.out.println("[5] - \uD83C\uDFC6 Show Achievements");
        System.out.println("[0] - \uD83D\uDD1A EXIT GAME");
    }

    public void choiceHandler(int choice, Player player, GameEngine gameEngine) {
        switch (choice) {
            case 1:
                System.out.println("Going on an adventure");
                gameEngine.gameLoop(player);
                break;
            case 2:
                System.out.println("Show player info");
                showPlayerInfo(player);
                break;
            case 3:
                System.out.println("Go to the Shop");
                Shop.menu(player);
                break;
            case 4:
                System.out.println("Change difficulty");
                setDifficulty(gameEngine, player);
                break;
            case 5:
                System.out.println("Achievements:");
                if (player.getAchievements().isEmpty()) {
                    System.out.println("No achievements unlocked yet");
                } else {
                    player.getAchievements().forEach(System.out::println);
                }
                break;
            case 0:
                System.out.println("EXIT GAME");
                break;
            default:
                System.out.println("❌ Wrong input!");
                break;
        }
    }

    /**
     * Skriver ut information om spelare
     * @param player Berörd spelare
     */
    public void showPlayerInfo(Player player) {
        System.out.println("\uD83D\uDC64 Name: " + player.getName());
        System.out.println("⭐ Level: " + player.getLevel());
        System.out.println("\uD83D\uDCCA XP: " + player.getXp());
        System.out.println("\uD83D\uDC9A Current/Total HP: " + player.getTotalHp() + "/" + player.getCurrentHp());
        System.out.println("\uD83D\uDCB0 Gold: " + player.getGoldAmount());
        System.out.println("\uD83D\uDDE1\uFE0F Weapon: " + player.getWeapon().getName());
        System.out.println("\uD83D\uDCA5 Weapon Damage: " + player.getWeapon().getDamage() + " (excluding Special Attack)");
        System.out.println("⤴\uFE0F Special Attack: "  + (player.hasAlwaysSpecialAttack() ? "Unlocked (+25% damage)" : "Not yet mastered"));
        System.out.println();;
    }

    public void setDifficulty(GameEngine gameEngine, Player player) {
        System.out.println("Set difficulty");
        System.out.println("[1] - \uD83D\uDE08 Easy");
        System.out.println("[2] - \uD83D\uDC7F Medium");
        System.out.println("[3] - \uD83D\uDC80 Hard");
        int choice = InputHandler.getInt(1, 3);
        Difficulty difficulty = switch (choice) {
            case 1 -> Difficulty.EASY;
            case 2 -> Difficulty.MEDIUM;
            case 3 -> Difficulty.HARD;
            default -> {
                System.out.println("❌ Wrong input!");
                yield null;
            }
        };

        if (difficulty != null) {
            gameEngine.setDifficulty(difficulty);
            gameEngine.applyDifficultyToPlayer(player);
        }
    }
}
