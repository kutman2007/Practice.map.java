import java.util.HashMap;
import java.util.ArrayList;

public class Task14 {
    public static void main(String[] args) {
        String[] words = {"hi", "book", "java", "sun", "loop", "map"};
        HashMap<Integer, ArrayList<String>> lengthGroups = new HashMap<>();
        
        for(String word : words) {
            int len = word.length();
            
            if(!lengthGroups.containsKey(len)) {
                lengthGroups.put(len, new ArrayList<>());
            }
            lengthGroups.get(len).add(word);
        }
        
        System.out.println("words grouped by length:");
        for(Integer len : lengthGroups.keySet()) {
            System.out.println(len + " > " + lengthGroups.get(len));
        }
    }
}
