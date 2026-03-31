package se.dsve.game;

import se.dsve.character.Player;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Händelsehanterare, ska göra utskrifter på skärmen samt logga
 */
public class ConsoleEventListener implements GameEventListener {
    private static final Logger logger = LoggerFactory.getLogger(ConsoleEventListener.class);

    @Override
    public void onEvent(GameEvent event) {

        if (event instanceof PlayerWonFightEvent e) {
            logger.info("⭐ " + e.getPlayer().getName() + " won the fight!");
        }

        if (event instanceof PlayerDiedEvent e) {
            logger.info("♰ " + e.getPlayer().getName() + " has died!");
        }

        if (event instanceof PlayerLostEvent e) {
            logger.info("♰ " + e.getPlayer().getName() + " lost the fight and died!");
        }

        if (event instanceof TreasureFoundEvent e) {
            logger.info("\uD83D\uDCB0 You found a treasure chest!");
            logger.info("\uD83D\uDCB0 " + e.getPlayer().getName() + " found " + e.getGold() + " gold!");
        }

        if (event instanceof PlayerWonGameEvent e) {
            logger.info("⭐ "+ e.getPlayer().getName() +" reached level 10 and won the game!");
        }

        if (event instanceof VictoryEarningsEvent e) {
            Player p = e.getPlayer();
            logger.info("\uD83D\uDCB0 " +e.getPlayer().getName()+ " has " + p.getCurrentHp() + " HP left and earned " + e.getGoldReward() + " gold!");
            logger.info("\uD83D\uDCB0 "+e.getPlayer().getName()+" has " + p.getXp() + " XP and are at level " + p.getLevel() + "!");
        }

        if (event instanceof AchievementReachedEvent e) {
            logger.info("\uD83E\uDD47 "+e.getPlayer().getName() + " has reached a new achievement: " + e.getAchievements());
        }

        if (event instanceof LevelUpEvent e) {
            logger.info("⬆\uFE0F " + e.getPlayer().getName() + " leveled up!");
        }
    }
}