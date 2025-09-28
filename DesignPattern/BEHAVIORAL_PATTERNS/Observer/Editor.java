package BEHAVIORAL_PATTERNS.Observer;

public class Editor {
    public EventManager eventManager = new EventManager( "open", "save","close" );
    String file = "";
    void openFile(String file) {
        this.file = file;
        System.out.println("Editor: Opening file " + file);
        eventManager.notify("open", file);
    }
    void saveFile() {
        System.out.println("Editor: Saving file " + file);
        eventManager.notify("save", file);
    }
    void closeFile() {
        System.out.println("Editor: Closing file " + file);
        eventManager.notify("close", file);
    }

}
