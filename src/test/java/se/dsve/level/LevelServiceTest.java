package se.dsve.level;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import se.dsve.character.BaseWeapon;
import se.dsve.character.Player;
import se.dsve.game.GameEngine;

import static org.junit.jupiter.api.Assertions.*;

class LevelServiceTest {

    private LevelService levelService;
    private Player player;
    private GameEngine engine;

    @BeforeEach
    void setup() {
        levelService = new LevelService();
        engine = new GameEngine();

        // Skapa en spelare med ett vapen (krävs av Player)
        player = new Player("Per", 100, new BaseWeapon("Sopkvasten", 10));
        player.setTotalHp(engine.getStartHP());
        player.setCurrentHp(engine.getStartHP());
    }

    @Test
    @DisplayName("Upp en level när man samlat på sig erforderligt med XP")
    void playerShouldLevelUpWhenXpIsEnough() {
        // Arrange
        int requiredXp = engine.getLevelXp();
        player.setXp(requiredXp);

        // Act
        levelService.levelUp(player, engine);

        // Assert
        assertEquals(2, player.getLevel());
    }

    @Test
    @DisplayName("Går man upp en level så ska man få mer HP")
    void levelUpShouldIncreasePlayerHp() {
        // Arrange
        int requiredXp = engine.getLevelXp();
        player.setXp(requiredXp);
        int oldHp = player.getTotalHp();

        // Act
        levelService.levelUp(player, engine);

        // Assert
        assertTrue(player.getTotalHp() > oldHp);
        assertEquals(player.getTotalHp(), player.getCurrentHp());
    }

    @Test
    @DisplayName("Mängden XP nollställs efter att man har gått upp i level")
    void levelUpShouldReduceXpAfterLeveling() {
        // Arrange
        int requiredXp = engine.getLevelXp();
        player.setXp(requiredXp + 10); // lite extra XP

        // Act
        levelService.levelUp(player, engine);

        // Assert
        assertEquals(10, player.getXp());
    }

    @Test
    @DisplayName("Kollar att man kommer upp i fler levels om man får mycket XP på en gång")
    void multipleLevelUpsShouldWorkCorrectly() {
        // Arrange
        int requiredXp = engine.getLevelXp();  // 50 XP
        player.setXp(requiredXp * 3); // tillräckligt för två level-ups

        // Act
        levelService.levelUp(player, engine);

        // Assert
        assertEquals(3, player.getLevel());
    }

    @Test
    @DisplayName("Testar att spelaren blir en Adventurer när han nått level 5")
    void achievementShouldUnlockAtLevel5() {
        // Ge spelaren XP för 4 level-ups
        player.setXp(engine.getLevelXp() + 60 + 70 + 80 + 90);

        levelService.levelUp(player, engine);

        assertTrue(player.getAchievements().contains("Level 5 - Adventurer"));
    }
}
