package se.dsve.game;

import se.dsve.character.Player;

/**
 * Händelse, spelaren vann slaget
 */
public class PlayerWonFightEvent implements GameEvent {
    private final Player player;

    public PlayerWonFightEvent(Player player) {
        this.player = player;
    }

    public Player getPlayer() { return player; }

}