import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Product {
    private String name;
    private double price;
    private String department;
    private boolean available;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    @Override
    public String toString() {
        return name + " ($" + price + ")";
    }
}

public class GroupByDepartmentDemo {
    public static void main(String[] args) {
        // Create products
        Product p1 = new Product();
        p1.setName("Laptop");
        p1.setPrice(50000);
        p1.setDepartment("Electronics");
        p1.setAvailable(true);

        Product p2 = new Product();
        p2.setName("Desktop");
        p2.setPrice(20000);
        p2.setDepartment("Electronics");
        p2.setAvailable(true);

        Product p3 = new Product();
        p3.setName("T-Shirt");
        p3.setPrice(500);
        p3.setDepartment("Clothing");
        p3.setAvailable(true);

        Product p4 = new Product();
        p4.setName("Jeans");
        p4.setPrice(1200);
        p4.setDepartment("Clothing");
        p4.setAvailable(true);

        // Create list of all products
        List<Product> allProducts = Arrays.asList(p1, p2, p3, p4);

        System.out.println("=== ALL PRODUCTS ===");
        allProducts.forEach(System.out::println);

        // Group products by department
        Map<String, List<Product>> productsByDepartment = allProducts.stream()
                .collect(Collectors.groupingBy(Product::getDepartment));

        // Print the grouped results
        System.out.println("\n=== GROUPED BY DEPARTMENT ===");
        productsByDepartment.forEach((department, products) -> {
            System.out.println("\n" + department + " (" + products.size() + " items):");
            products.forEach(product -> System.out.println("  • " + product));
        });
    }
}
