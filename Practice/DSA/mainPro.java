package DSA;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class mainPro {
    public static void main(String[] args) {
        // Create first product
        Product p1 = new Product();
        p1.setName("Laptop");
        p1.setPrice(50000);
        p1.setDepartment("Electronics");
        p1.setAvailable(true);

        // Create second product
        Product p2 = new Product();
        p2.setName("Desktop");
        p2.setPrice(20000);
        p2.setDepartment("Electronics");
        p2.setAvailable(true);

        // Create third product for different department
        Product p3 = new Product();
        p3.setName("T-Shirt");
        p3.setPrice(500);
        p3.setDepartment("Clothing");
        p3.setAvailable(true);

        // Create list of all products
        List<Product> allProducts = Arrays.asList(p1, p2, p3);

        // Group products by department
        Map<String, List<Product>> productsByDepartment = allProducts.stream()
                .collect(Collectors.groupingBy(Product::getDepartment));

        // Print the grouped results
        System.out.println("Products grouped by Department:");
        productsByDepartment.forEach((department, products) -> {
            System.out.println("\n" + department + " Department:");
            products.forEach(product -> 
                System.out.println("  - " + product.getName() + " ($" + product.getPrice() + ")")
            );
        });
    }
}
