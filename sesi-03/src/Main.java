import java.util.ArrayList;
import java.util.List;


// Orders (ArrayList)
// (Order) id, amount, invoice_number, email

// Output
// Masukan Data Order :
// id : 123
// amount : 100000
// invoice_number : INV-123
// email : na@mail.com

// Apakah anda ingin memasukan data order lagi? (y/n) : y

// Masukan Data Order :
// id : 123
// amount : 100000
// invoice_number : INV-123
// email : na@mail.com

// Data List Order :
// 1. id : 123, amount : 100000, invoice_number : INV-123, email : na@mail.com
// 2. id : 123, amount : 100000, invoice_number : INV-123, email : na@mail.com


public class Main {
    public static void main(String[] args) {
        // Class = Blueprint = Kerangka
        class User {
            // Properties / Field / Attribute
            String name;
            String email;
            String phone_number;

            // Constructor = Method
            User(String name, String email, String phone_number) {
                this.name = name;
                this.email = email;
                this.phone_number = phone_number;
            }

            // Method biasa
            void getUserInfo(){
                // this = object sedang diakses / lagi aktif
                System.out.println("Name: " + this.name);
                System.out.println("Email: " + this.email);
                System.out.println("Phone Number: " + this.phone_number);
            }
        }

        User enrico = new User("Enrico", "nrcfrld@gmail.com", "081234567890"); // proses instansiasi / membuat sebuah object
        User budi = new User("Budi", "budi@mail.com", "081234567891");
        User bambang = new User("Bambang", "bambang@mail.com", "081234567892");

        // ArrayList
        List<User> users = new ArrayList<>();

        users.add(enrico);
        users.add(budi);
        users.add(bambang);

        for(User user : users){
            user.getUserInfo();
        }
    }
}