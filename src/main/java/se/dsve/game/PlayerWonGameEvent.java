package se.dsve.game;

import se.dsve.character.Player;

/**
 * Händelse, spelaren vann slaget
 */
public class PlayerWonGameEvent implements GameEvent {
    private final Player player;

    public PlayerWonGameEvent(Player player) {
        this.player = player;
    }

    public Player getPlayer() { return player; }

}