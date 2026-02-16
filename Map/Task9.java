import java.util.HashMap;
import java.util.Map;

public class Task9 {
    public static void main(String[] args) {
        HashMap<String, Integer> students = new HashMap<>();
        
        students.put("Aida", 85);
        students.put("Azat", 92);
        students.put("Dana", 77);
        students.put("Mira", 88);
        
        // key
        System.out.println("Keys:");
        for(String name : students.keySet()) {
            System.out.println("  " + name);
        }
        
        // value
        System.out.println("Values:");
        for(int score : students.values()) {
            System.out.println("  " + score);
        }
        
        // entries
        System.out.println("Key=Value:");
        for(Map.Entry<String, Integer> entry : students.entrySet()) {
            System.out.println("  " + entry.getKey() + " = " + entry.getValue());
        }
    }
}