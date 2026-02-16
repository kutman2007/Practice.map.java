import java.util.HashMap;

public class Task20 {
    public static void main(String[] args) {
        HashMap<String, Integer> scores1 = new HashMap<>();
        scores1.put("Aida", 40);
        scores1.put("Azat", 35);
        scores1.put("Dana", 50);
        
        HashMap<String, Integer> scores2 = new HashMap<>();
        scores2.put("Azat", 10);
        scores2.put("Dana", 5);
        scores2.put("Mira", 45);
        
        System.out.println("Initial scores1: " + scores1);
        System.out.println("Additional scores2: " + scores2);
        
        
        for(String name : scores2.keySet()) {
            if(scores1.containsKey(name)) {
                scores1.put(name, scores1.get(name) + scores2.get(name));
            } else {
                scores1.put(name, scores2.get(name));
            }
        }
        
        System.out.println("Final combined scores: " + scores1);
    }
}