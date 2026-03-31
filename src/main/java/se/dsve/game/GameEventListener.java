package se.dsve.game;

// PN: interface som implementeras av alla händelsehanterare
public interface GameEventListener {
    void onEvent(GameEvent event);
}
