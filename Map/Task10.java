import java.util.HashMap;

public class Task10 {
    public static void main(String[] args) {
        HashMap<String, Integer> students = new HashMap<>();
        
        students.put("Aida", 85);
        students.put("Azat", 92);
        students.put("Dana", 77);
        students.put("Mira", 88);
        students.put("John", 79);
        
        int count = 0;
        for(int score : students.values()) {
            if(score >= 80) {
                count++;
            }
        }
        
        System.out.println("Students with score >= 80: " + count);
        System.out.println("All students: " + students);
    }
}