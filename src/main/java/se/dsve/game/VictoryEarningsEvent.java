package se.dsve.game;

import se.dsve.character.Player;

/**
 * Händelse, spelaren vann guld
 */
public class VictoryEarningsEvent implements GameEvent {
    private final Player player;
    private final int goldReward;

    public VictoryEarningsEvent(Player player, int goldReward) {
        this.player = player;
        this.goldReward = goldReward;
    }

    public Player getPlayer() { return player; }
    public int getGoldReward() { return goldReward; }
}
