package se.dsve.level;

import se.dsve.character.Player;
import se.dsve.game.*;

/**
 * Refaktorerad klass för Level
 */
public class LevelService {

    private static final int LEVEL_HP_INCREASE = 10;

    public void levelUp(Player player, GameEngine gameEngine) {

        while (player.getXp() >= gameEngine.getLevelXp()) {

            // Ny level
            player.setLevel(player.getLevel() + 1);

            // En achievements registeras när spelaren når level 5
            if (player.getLevel() == 5) {
                player.unlockAchievement("Level 5 - Adventurer");
            }

            // Minska XP
            player.setXp(player.getXp() - gameEngine.getLevelXp());

            // Öka HP
            player.setTotalHp(player.getTotalHp() + LEVEL_HP_INCREASE);
            player.setCurrentHp(player.getTotalHp());

            // Uppgradera vapen
            player.setWeapon(new WeaponUpEnchantment(player.getWeapon()));

            // Feedback
            EventManager.getInstance().notify(new LevelUpEvent(player));

            // Increase XP requirement for next level
            gameEngine.increaseLevelXp();
        }
    }
}
