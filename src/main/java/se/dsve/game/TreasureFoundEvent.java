package se.dsve.game;

import se.dsve.character.Player;

/**
 * Händelse, spelaren hittade en skatt
 */
public class TreasureFoundEvent implements GameEvent {
    private final Player player;
    private final int gold;

    public TreasureFoundEvent(Player player, int gold) {
        this.player = player;
        this.gold = gold;
    }

    public Player getPlayer() { return player; }
    public int getGold() { return gold; }
}
