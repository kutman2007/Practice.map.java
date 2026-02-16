import java.util.HashMap;

public class Task5 {
    public static void main(String[] args) {
        HashMap<String, Integer> students = new HashMap<>();
        
        System.out.println("Is empty? " + students.isEmpty());
        
        students.put("Aida", 85);
        students.put("Azat", 92);
        students.put("Dana", 77);
        
        System.out.println("After adding: " + students);
        System.out.println("Is empty? " + students.isEmpty());
        
        students.clear();
        System.out.println("After clear: " + students);
        System.out.println("Is empty? " + students.isEmpty());
        
        // Re-insert for next tasks
        students.put("Aida", 85);
        students.put("Azat", 92);
        students.put("Dana", 77);
        System.out.println("Re-inserted: " + students);
    }
}