import java.util.Scanner;

class studentInfo {
    String product;
    double price;
    int quantity;
    
    void displayTotalValue() {
        double total = price * quantity;
        System.out.println("=== Stock Summary ===");
        System.out.println("Product: " + product);
        System.out.println("Total Value: " + total);
    }
}

    public class Main {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            
            studentInfo item = new studentInfo();
            
            System.out.print("Enter Product: ");
            item.product = input.nextLine();
            
            System.out.print("Enter Price: ");
            item.price = input.nextDouble();
            
            System.out.print("Enter Quantity: ");
            item.quantity = input.nextInt();
            
            System.out.println(" ");
            
            item.displayTotalValue();
        }
    }