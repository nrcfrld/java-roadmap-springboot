import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // List / ArrayList 
        List<String> items = new ArrayList<>();

        // Scanner to read user input
        Scanner scanner = new Scanner(System.in);

        char next = 'Y';

        while(next == 'Y'){
            System.out.print("Enter a new item to add : ");
            String item = scanner.nextLine();
            items.add(item);

            System.out.print("Do you want to add another item ? (Y/N)");
            next = scanner.next().toUpperCase().charAt(0);
            scanner.nextLine(); // Consume the newline character
        }

        for(String item : items){
            // tujuan kita loop 
            // 1. nampilin 1-1
            // 2. bisa diolah lagi
            // 3. pencarian
            System.out.println(item);
        }

        scanner.close();
    }
}