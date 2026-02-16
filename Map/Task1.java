 import java.util.HashMap;

public class Task1 {
    public static void main(String[] args) {
        HashMap<String, Integer> students = new HashMap<>();
        
        students.put("Aida", 85);
        students.put("Azat", 92);
        students.put("Dana", 77);
        
        System.out.println("Map: " + students);
        System.out.println("Size: " + students.size());
    }
} 
