

public class Product {
     int id;
     String name;
     double price;
public Product(int id, String name,double price){
       this.id=id;
       this.name=name;
       this.price=price;
}
public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }    
    
public void applyDiscount(double percentage) {
        if (percentage >= 0 && percentage <= 100) {
            // Calculate the discount amount
            double discountAmount = this.price * (percentage / 100.0);
            
            // Update the price
            this.price = this.price - discountAmount;
            
            System.out.println("Applied " + percentage + "% discount to " + this.name);
        } else {
            System.out.println("Invalid discount percentage: " + percentage + "%. Must be between 0 and 100.");
        }
    }

    // Method to display product information
    @Override
    public String toString() {
        // Formats the price to two decimal places for better currency display
        return String.format("Product ID: %d, Name: %s, Price: $%.2f", id, name, price);
    }
}

