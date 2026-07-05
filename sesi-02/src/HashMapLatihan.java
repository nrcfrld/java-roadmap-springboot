import java.util.Map;
import java.util.HashMap;

public class HashMapLatihan {
    public static void main(String[] args){
        // HashMap
        // { key : value }
        Map<String, String> items = new HashMap<>();
        // { 1 : "Apple" }

        items.put("ABC-123", "Mangga");
        items.put("ABC-124", "Semangka");

        System.out.println(items.get("ABC-123"));

        // Budi, Siti, Joko
        // 0, 0, 0

        // Silahkan Masukan pilihan anda : Budi +1
        // Apakah ingin memilih lagi ? (Y/N) : Y
        // Silahkan Masukan pilihan anda : Siti +1
        // Apakah ingin memilih lagi ? (Y/N) : N

        // Budi : 1
        // Siti : 1
        // Joko : 0

    }
}
