import java.util.HashMap;

public class Task4 {
    public static void main(String[] args) {
        HashMap<String, Integer> students = new HashMap<>();
        
        students.put("Aida", 85);
        students.put("Azat", 92);
        students.put("Dana", 77);
        
        System.out.println("Original: " + students);
        
        // Remove 
        Integer removed = students.remove("Azat");
        if(removed != null) {
            System.out.println("Removed Azat with score: " + removed);
        } else {
            System.out.println("Azat not found");
        }
        
        // Try remove 
        Integer removed2 = students.remove("NonExisting");
        if(removed2 != null) {
            System.out.println("Removed: " + removed2);
        } else {
            System.out.println("NonExisting not found - nothing removed");
        }
        
        System.out.println("After removals: " + students);
    }
}