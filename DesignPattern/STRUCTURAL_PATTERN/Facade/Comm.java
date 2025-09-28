package STRUCTURAL_PATTERN.Facade;

public class Comm {
    public void send(String data) {
        System.out.println("Sending data: " + data);
   }
   public void receive(String data) {
        System.out.println("Received data: " + data);
   } 
}
