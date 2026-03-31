package se.dsve.gameservice;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import se.dsve.character.BaseWeapon;
import se.dsve.character.Player;
import se.dsve.game.GameEngine;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class GameServiceTest {
    @Test
    @DisplayName("Lägsta antal XP för att få en ny level ökar med 10 varje gång man går upp i en ny level")
    void increaseLevelXp_ShouldIncreaseByTen() {
        GameEngine engine = new GameEngine();
        int before = engine.getLevelXp();
        System.out.println(before);

        engine.increaseLevelXp();

        System.out.println(engine.getLevelXp());

        assertEquals(before + 10, engine.getLevelXp());
    }

    @Test
    @DisplayName("När man anropar denna metod ska alla värden resettas")
    void resetPlayerStats_ShouldResetAllPlayerValues() {
        GameEngine engine = new GameEngine();
        Player player = new Player("Test", 100, new BaseWeapon("Sword", 50));

        engine.resetPlayerStats(player);

        assertEquals(1, player.getLevel());
        assertEquals(0, player.getXp());
        assertEquals(engine.getStartHP(), player.getTotalHp());
        assertEquals(engine.getStartHP(), player.getCurrentHp());
        assertEquals(0, player.getGoldAmount());
        assertEquals(engine.getWeaponDamage(), player.getWeapon().getDamage());
    }

}
