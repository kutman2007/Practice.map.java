import java.util.HashMap;

public class Task2 {
    public static void main(String[] args) {
        HashMap<String, Integer> students = new HashMap<>();
        
        students.put("Aida", 85);
        students.put("Azat", 92);
        students.put("Dana", 77);
        
        // Check Aida
        if(students.containsKey("Aida")) {
            System.out.println("Aida's score: " + students.get("Aida"));
        } else {
            System.out.println("Aida not found");
        }
        
        // Check Mira
        if(students.containsKey("Mira")) {
            System.out.println("Mira's score: " + students.get("Mira"));
        } else {
            System.out.println("Mira not found");
        }
    }
}