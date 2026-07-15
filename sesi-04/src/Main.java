import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Create a Product object
        Product product = new Product();
        boolean validInput = false;

        // Get input user
        while(!validInput){
            try{
                System.out.print("Enter product ID: ");
                int id = scanner.nextInt();
                scanner.nextLine(); // Consume the newline character
                product.setId(id);
                validInput = true;
            } catch(Exception e){
                System.out.println("Invalid input. Input harus berupa angka dan tidak boleh negatif.");
                scanner.nextLine(); // Clear the invalid input
            }
        }

        System.out.print("Enter product name: ");
        String name = scanner.nextLine();
        product.setName(name);
        System.out.print("Enter product quantity: ");
        int quantity = scanner.nextInt();
        product.setQuantity(quantity);
        System.out.print("Enter product price: ");
        double price = scanner.nextDouble();
        product.setPrice(price);

        

        // Display product information
        System.out.println("\nProduct Information:");
        System.out.println("ID: " + product.getId());
        System.out.println("Name: " + product.getName());
        System.out.println("Quantity: " + product.getQuantity());
        System.out.println("Price: " + product.getPrice());
    }
}
