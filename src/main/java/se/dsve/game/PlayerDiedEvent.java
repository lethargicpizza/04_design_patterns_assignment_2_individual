package se.dsve.game;

import se.dsve.character.Player;

/**
 * Händelse, spelaren dog
 */
public class PlayerDiedEvent implements GameEvent {
    private final Player player;

    public PlayerDiedEvent(Player player) {
        this.player = player;
    }

    public Player getPlayer() { return player; }
}
