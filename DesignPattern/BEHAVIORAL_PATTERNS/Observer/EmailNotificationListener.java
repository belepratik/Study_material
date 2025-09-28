package BEHAVIORAL_PATTERNS.Observer;

public class EmailNotificationListener implements EventListener {
    @Override
    public void notify(String eventType, String file) {
        System.out.println("Email Notification: Event '" + eventType + "' occurred for file: " + file);
    }
    
}
