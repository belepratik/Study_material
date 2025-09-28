package STRUCTURAL_PATTERN.Composite;

public class client {
    public static void main(String[] args) {
        composite com = new composite("PC");
        Equipment cpu = new Equipment("CPU", 300);
        Equipment ram = new Equipment("RAM", 100);  
        Equipment hdd = new Equipment("HDD", 500);

        composite memory = new composite("Memory");
        Equipment memory1 = new Equipment("Memory1", 200);
        Equipment memory2 = new Equipment("Memory2", 300);

        com.add(cpu).add(ram).add(hdd).add(memory);
        memory.add(memory1).add(memory2);
        
        System.out.println("Total Price of " + com.getName() + ": " + com.getPrice());
        System.out.println("Total Price of Memory: " + memory.getPrice());
    }
}
