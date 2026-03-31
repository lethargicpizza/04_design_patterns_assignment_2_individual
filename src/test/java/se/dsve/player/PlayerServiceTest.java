package se.dsve.player;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import se.dsve.character.BaseWeapon;
import se.dsve.character.Player;

import static org.junit.jupiter.api.Assertions.*;

class PlayerServiceTest {

    private Player player;

    @BeforeEach
    void setup() {
        player = new Player("Test", 100, new BaseWeapon("Stick", 5));
    }

    @Test
    @DisplayName("Ser till att man verkligen får mer XP om man vinner mer XP")
    void increaseXpShouldAddXp() {
        player.increaseXP(30);
        assertEquals(30, player.getXp());
    }

    @Test
    @DisplayName("Ser till att man verkligen får mer guld om man vinner mer guld")
    void addGoldShouldIncreaseGoldAmount() {
        player.addGold(50);
        assertEquals(50, player.getGoldAmount());
    }

    @Test
    @DisplayName("För statistik på hur många monster man har dödat")
    void addMonsterKillShouldIncreaseKillCount() {
        player.addMonsterKill();
        player.addMonsterKill();
        assertEquals(2, player.getMonstersDefeated());
    }

    @Test
    @DisplayName("Uppnår första Achievement")
    void unlockAchievementShouldAddAchievement() {
        player.unlockAchievement("First Blood");
        assertTrue(player.getAchievements().contains("First Blood"));
    }

    @Test
    @DisplayName("Dubletter får inte förekomma")
    void unlockAchievementShouldNotDuplicateAchievements() {
        player.unlockAchievement("Champion");
        player.unlockAchievement("Champion");
        assertEquals(1, player.getAchievements().size());
    }
}