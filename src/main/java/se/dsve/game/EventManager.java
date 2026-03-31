package se.dsve.game;

import java.util.ArrayList;
import java.util.List;

/**
 * Händelsehanterare med Singleton - det räcker med en klass
 */
public class EventManager {
    private static final EventManager instance = new EventManager();

    private final List<GameEventListener> listeners = new ArrayList<>();

    private EventManager() {}

    public void addListener(GameEventListener listener) {
        listeners.add(listener);
    }

    public void notify(GameEvent event) {
        for (GameEventListener listener : listeners) {
            listener.onEvent(event);
        }
    }

    public static EventManager getInstance() {
        return instance;
    }
}
