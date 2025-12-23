public class ProductDiscountDemo {
    public static void main(String[] args) {
        // Create 2 product objects
        
        // Product 1: Laptop
        Product laptop = new Product(101, "High-End Laptop", 1200.00);
        System.out.println("--- Initial State ---");
        System.out.println(laptop); 

        // Apply a 10% discount
        System.out.println("\n--- Applying Discount 1 ---");
        laptop.applyDiscount(10.0);
        System.out.println(laptop); // Display updated price
        
        // Product 2: Headphones
        Product headphones = new Product(205, "Wireless Headphones", 150.99);
        System.out.println("\n--- Initial State ---");
        System.out.println(headphones);

        // Apply a 25% discount
        System.out.println("\n--- Applying Discount 2 ---");
        headphones.applyDiscount(25.0);
        System.out.println(headphones); // Display updated price
        
        // Apply another discount to the laptop (just to show it works on the new price)
        System.out.println("\n--- Applying a Second Discount to Laptop ---");
        laptop.applyDiscount(5.0); // 5% discount on the already discounted price
        System.out.println(laptop);
    }
}   




