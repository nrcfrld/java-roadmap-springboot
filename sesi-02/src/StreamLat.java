import java.util.List;
import java.util.ArrayList;


public class StreamLat {
    public static void main(String[] args){
        List<Integer> scores = new ArrayList<>();
        scores.add(90); // A
        scores.add(80); // B
        scores.add(70); // C
        scores.add(50); // D

        // Manual Filtering
        // List<Integer> filteredScores = new ArrayList<>();

        // for(Integer score : scores){
        //     if(score >= 75){
        //         filteredScores.add(score);
        //     }
        // }

        // System.out.println(filteredScores);

        // Stream Filtering
        // List<Integer> filteredScores = scores.stream().filter(score -> score >= 75).toList();
        
       System.out.println(scores.stream().map(score -> {
            if(score >= 90){
                return "A";
            } else if(score >= 80){
                return "B";
            } else if(score >= 70){
                return "C";
            } else {
                return "D";
            }
        }));
    }
}
