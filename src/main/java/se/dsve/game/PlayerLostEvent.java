package se.dsve.game;

import se.dsve.character.Player;

/**
 * Händelse, spelaren förlorade
 */
public class PlayerLostEvent implements GameEvent {
    private final Player player;

    public PlayerLostEvent(Player player) {
        this.player = player;
    }

    public Player getPlayer() { return player; }
}
