package se.dsve;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import se.dsve.character.BaseWeapon;
import se.dsve.character.Player;
import se.dsve.character.WeaponComponent;
import se.dsve.game.GameEngine;
import se.dsve.menu.Menu;
import se.dsve.utils.InputHandler;

public class Main {
    private static final Logger logger = LoggerFactory.getLogger(Main.class);
    public static void main(String[] args) {
        System.out.println("Welcome to Adventure Awaits");
        GameEngine gameEngine = new GameEngine();

        // Skapa ett vapen
        int weaponDamage = gameEngine.getWeaponDamage();
        WeaponComponent weapon = createNewWeapon(weaponDamage);

        // Skapa en karaktär
        int startHp = gameEngine.getStartHP();
        Player player = createNewPlayer(startHp, weapon);

        // Starta spelet
        Menu menu = new Menu();
        menu.start(player, gameEngine);
    }

    private static WeaponComponent createNewWeapon (int weaponDamage){
        System.out.println("" +
                "\uD83D\uDDE1\uFE0F Give the weapon a suiting name: ");
        String weaponName = InputHandler.getString();

        return new BaseWeapon(weaponName, weaponDamage);
    }

    private static Player createNewPlayer(int startHp, WeaponComponent weapon){
        System.out.println("\uD83D\uDC64 Give the hero a proper name: ");
        String heroName = InputHandler.getString();

        return new Player(heroName, startHp, weapon);
    }
}
