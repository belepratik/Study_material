/**
 * OBSERVER PATTERN - SIMPLIFIED VERSION
 * 
 * This ONE file shows everything about Observer Pattern!
 * 
 * INTERVIEW KEY POINTS:
 * 1. One-to-many dependency between objects
 * 2. When one object changes, all dependents are notified
 * 3. Subject (Observable) maintains list of Observers
 * 4. Loose coupling between Subject and Observers
 */

import java.util.ArrayList;
import java.util.List;

// STEP 1: Observer interface - defines what observers can do
interface Observer {
    void update(String message); // This method gets called when something changes
}

// STEP 2: Subject interface - defines what observable objects can do
interface Subject {
    void addObserver(Observer observer);    // Add someone to notify
    void removeObserver(Observer observer); // Remove someone from notifications
    void notifyObservers(String message);   // Tell everyone about changes
}

// STEP 3: Concrete Subject - The thing being watched
class NewsAgency implements Subject {
    private List<Observer> observers = new ArrayList<>();
    private String latestNews;
    
    public NewsAgency() {
        System.out.println("[NEWS AGENCY] News Agency created!");
    }
    
    // Add observer to the list
    public void addObserver(Observer observer) {
        observers.add(observer);
        System.out.println("[NEWS AGENCY] New subscriber added! Total subscribers: " + observers.size());
    }
    
    // Remove observer from the list
    public void removeObserver(Observer observer) {
        observers.remove(observer);
        System.out.println("[NEWS AGENCY] Subscriber removed! Total subscribers: " + observers.size());
    }
    
    // Notify all observers about the change
    public void notifyObservers(String message) {
        System.out.println("[NEWS AGENCY] Broadcasting news to " + observers.size() + " subscribers...");
        for (Observer observer : observers) {
            observer.update(message);
        }
    }
    
    // Business method - when news changes, notify everyone
    public void publishNews(String news) {
        this.latestNews = news;
        System.out.println("[NEWS AGENCY] BREAKING NEWS: " + news);
        notifyObservers(news); // Notify all observers!
    }
    
    public String getLatestNews() {
        return latestNews;
    }
}

// STEP 4: Concrete Observers - The things that watch for changes
class TVChannel implements Observer {
    private String channelName;
    
    public TVChannel(String channelName) {
        this.channelName = channelName;
        System.out.println("[TV] " + channelName + " TV channel created!");
    }
    
    // This method is called when news changes
    public void update(String message) {
        System.out.println("[TV] " + channelName + " received news: " + message);
        System.out.println("[TV] " + channelName + " is now broadcasting this news!");
    }
}

class Website implements Observer {
    private String websiteName;
    
    public Website(String websiteName) {
        this.websiteName = websiteName;
        System.out.println("[WEBSITE] " + websiteName + " website created!");
    }
    
    // This method is called when news changes
    public void update(String message) {
        System.out.println("[WEBSITE] " + websiteName + " received news: " + message);
        System.out.println("[WEBSITE] " + websiteName + " published article online!");
    }
}

class MobileApp implements Observer {
    private String appName;
    
    public MobileApp(String appName) {
        this.appName = appName;
        System.out.println("[MOBILE] " + appName + " app created!");
    }
    
    // This method is called when news changes
    public void update(String message) {
        System.out.println("[MOBILE] " + appName + " received news: " + message);
        System.out.println("[MOBILE] " + appName + " sent push notification!");
    }
}

// STEP 5: Demo class
public class ObserverPattern {
    
    public static void demonstrateObserver() {
        System.out.println("=== OBSERVER PATTERN DEMONSTRATION ===");
        System.out.println("News Agency will notify TV, Website, and Mobile App\n");
        
        // Create the subject (thing being observed)
        NewsAgency newsAgency = new NewsAgency();
        
        // Create observers (things that watch for changes)
        TVChannel cnnTV = new TVChannel("CNN");
        Website bbcWebsite = new Website("BBC News");
        MobileApp newsApp = new MobileApp("NewsApp");
        
        System.out.println("\n--- SUBSCRIBING TO NEWS AGENCY ---");
        
        // Subscribe observers to the subject
        newsAgency.addObserver(cnnTV);
        newsAgency.addObserver(bbcWebsite);
        newsAgency.addObserver(newsApp);
        
        System.out.println("\n--- PUBLISHING FIRST NEWS ---");
        
        // When news changes, all observers get notified automatically!
        newsAgency.publishNews("New COVID vaccine discovered!");
        
        System.out.println("\n--- PUBLISHING SECOND NEWS ---");
        
        newsAgency.publishNews("Stock market hits all-time high!");
        
        System.out.println("\n--- REMOVING ONE OBSERVER ---");
        
        // Remove one observer
        newsAgency.removeObserver(cnnTV);
        
        System.out.println("\n--- PUBLISHING THIRD NEWS ---");
        
        newsAgency.publishNews("Major earthquake in Japan!");
        
        System.out.println("\n=== KEY INSIGHT ===");
        System.out.println("✅ NewsAgency doesn't know WHO is listening");
        System.out.println("✅ Observers don't know about each other");
        System.out.println("✅ Easy to add/remove observers without changing NewsAgency");
        System.out.println("✅ Loose coupling between Subject and Observers");
    }
    
    public static void realWorldExample() {
        System.out.println("\n=== REAL WORLD EXAMPLE: YouTube Channel ===");
        
        // YouTube channel as Subject
        class YouTubeChannel implements Subject {
            private List<Observer> subscribers = new ArrayList<>();
            private String channelName;
            
            public YouTubeChannel(String name) {
                this.channelName = name;
                System.out.println("[YOUTUBE] Channel '" + name + "' created!");
            }
            
            public void addObserver(Observer observer) {
                subscribers.add(observer);
                System.out.println("[YOUTUBE] New subscriber! Total: " + subscribers.size());
            }
            
            public void removeObserver(Observer observer) {
                subscribers.remove(observer);
                System.out.println("[YOUTUBE] Subscriber left! Total: " + subscribers.size());
            }
            
            public void notifyObservers(String message) {
                System.out.println("[YOUTUBE] Notifying " + subscribers.size() + " subscribers...");
                for (Observer subscriber : subscribers) {
                    subscriber.update(message);
                }
            }
            
            public void uploadVideo(String videoTitle) {
                System.out.println("[YOUTUBE] " + channelName + " uploaded: " + videoTitle);
                notifyObservers("New video: " + videoTitle);
            }
        }
        
        // Subscriber as Observer
        class Subscriber implements Observer {
            private String name;
            
            public Subscriber(String name) {
                this.name = name;
            }
            
            public void update(String message) {
                System.out.println("[SUBSCRIBER] " + name + " got notification: " + message);
            }
        }
        
        // Demo
        YouTubeChannel techChannel = new YouTubeChannel("TechGuru");
        
        Subscriber alice = new Subscriber("Alice");
        Subscriber bob = new Subscriber("Bob");
        Subscriber charlie = new Subscriber("Charlie");
        
        techChannel.addObserver(alice);
        techChannel.addObserver(bob);
        techChannel.addObserver(charlie);
        
        techChannel.uploadVideo("10 Java Tips for Beginners");
        techChannel.uploadVideo("Design Patterns Explained");
    }
    
    public static void main(String[] args) {
        System.out.println("OBSERVER PATTERN - COMPLETE EXAMPLE");
        System.out.println("====================================\n");
        
        demonstrateObserver();
        realWorldExample();
        
        System.out.println("\n=== WHAT YOU LEARNED ===");
        System.out.println("- One object (Subject) notifies many objects (Observers)");
        System.out.println("- Observers register themselves with Subject");
        System.out.println("- When Subject changes, all Observers get notified");
        System.out.println("- Loose coupling - they don't know details about each other");
        
        System.out.println("\n=== OBSERVER PATTERN IDENTIFICATION ===");
        System.out.println("HOW TO RECOGNIZE OBSERVER PATTERN:");
        System.out.println("1. addObserver() / removeObserver() methods");
        System.out.println("2. notifyObservers() / notifyAll() methods");
        System.out.println("3. update() method in observer classes");
        System.out.println("4. List/Collection of observers in subject");
        System.out.println("5. One-to-many relationship");
        
        System.out.println("\nINTERVIEW READY!");
        System.out.println("You can now explain and code Observer pattern!");
    }
}
