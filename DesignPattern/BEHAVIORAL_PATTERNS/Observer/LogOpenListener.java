package BEHAVIORAL_PATTERNS.Observer;

public class LogOpenListener implements EventListener {
    @Override
    public void notify(String eventType, String file) {
        if ("open".equals(eventType)) {
            System.out.println("Log: File '" + file + "' has been opened.");
        }
    }
    
}
