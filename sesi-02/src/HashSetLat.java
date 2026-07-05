import java.util.Set;
import java.util.HashSet;

public class HashSetLat {
    public static void main(String[] args){
        // HashSet
        // { value }
        Set<String> items = new HashSet<>();

        boolean addFirstitem = items.add("Mangga"); // true
        boolean addSeconditem = items.add("Mangga"); // false

        System.out.println(addFirstitem);
        System.out.println(addSeconditem);
    }
}
