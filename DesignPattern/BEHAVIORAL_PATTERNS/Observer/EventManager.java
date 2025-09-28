package BEHAVIORAL_PATTERNS.Observer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class EventManager {
    Map<String, ArrayList<EventListener>> listeners = new HashMap<>();
    public EventManager(String... eventTypes) {
        for (String eventType : eventTypes) {
            listeners.put(eventType, new ArrayList<>());
        }
    }

    public void subscribe(String eventType, EventListener listener) {
        ArrayList<EventListener> users = listeners.get(eventType);
        if (users != null) {
            users.add(listener);
        }
    }

    public void unsubscribe(String eventType, EventListener listener) {
        ArrayList<EventListener> users = listeners.get(eventType);
        if (users != null) {
            users.remove(listener);
        }
    }

    public void notify(String eventType, String file) {
        ArrayList<EventListener> users = listeners.get(eventType);
        if (users != null) {
            for (EventListener listener : users) {
                listener.notify(eventType, file);
            }
        }
    }
}
