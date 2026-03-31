package se.dsve.game;

import se.dsve.character.Player;

public class LevelUpEvent implements GameEvent {
    private final Player player;

    public LevelUpEvent(Player player) {
        this.player = player;
    }

    public Player getPlayer() { return player; }
}
