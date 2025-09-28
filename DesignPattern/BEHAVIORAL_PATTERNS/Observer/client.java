package BEHAVIORAL_PATTERNS.Observer;

public class client {
    public static void main(String[] args) {
        Editor editor = new Editor();
        
        EmailNotificationListener emailListener = new EmailNotificationListener();
        LogOpenListener logListener = new LogOpenListener();

        editor.eventManager.subscribe("open", emailListener);
        editor.eventManager.subscribe("save", emailListener);
        editor.eventManager.subscribe("open", logListener);

        editor.openFile("example.txt");
        editor.saveFile();
        
    }
}
