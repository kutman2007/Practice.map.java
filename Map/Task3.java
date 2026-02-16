import java.util.HashMap;

public class Task3 {
    public static void main(String[] args) {
        HashMap<String, Integer> students = new HashMap<>();
        
        students.put("Aida", 85);
        students.put("Azat", 92);
        students.put("Dana", 77);
        
        System.out.println("Before update: " + students);
        
        int oldValue = students.put("Dana", 80);
        System.out.println("Old value for Dana: " + oldValue);
        System.out.println("After update: " + students);
    }
}
