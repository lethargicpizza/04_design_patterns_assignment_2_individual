package se.dsve.game;

import se.dsve.character.Player;

/**
 * Händelse, uppnådda Achievements
 */
public class AchievementReachedEvent implements GameEvent {
    private final Player player;
    private final String achievements;

    public AchievementReachedEvent(Player player, String achievements) {
        this.player = player;
        this.achievements = achievements;
    }

    public Player getPlayer() { return player; }
    public String getAchievements() { return achievements; }
}