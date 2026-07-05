import java.util.Scanner;

public class Index {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        OrderService orderService = new OrderService();

        char next = 'y';
        while(next == 'y') {
            System.out.println("Masukan Data Order :");
            System.out.print("id : ");
            String id = scanner.nextLine();
            System.out.print("amount : ");
            int amount = scanner.nextInt();
            scanner.nextLine(); // consume the newline character
            System.out.print("invoice_number : ");
            String invoice_number = scanner.nextLine();
            System.out.print("email : ");
            String email = scanner.nextLine();

            Order order = new Order(id, amount, invoice_number, email);
            
            orderService.addOrder(order);

            System.out.print("\nApakah anda ingin memasukan data order lagi? (y/n) : ");
            next = scanner.next().charAt(0);
            scanner.nextLine(); // consume the newline character
        }

        System.out.println("\nData List Order :");

        for(Order order : orderService.getOrders()) {
            System.out.println("id : " + order.id + ", amount : " + order.amount + ", invoice_number : " + order.invoice_number + ", email : " + order.email);
        }
    }
}
