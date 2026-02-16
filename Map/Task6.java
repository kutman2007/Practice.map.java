import java.util.HashMap;

public class Task6 {
    public static void main(String[] args) {
        HashMap<String, Integer> students = new HashMap<>();
        
        students.put("Aida", 85);
        students.put("Azat", 92);
        students.put("Dana", 77);
        
        // Check existing
        int score1 = students.getOrDefault("Aida", -1);
        if(score1 == -1) {
            System.out.println("Aida: Not found");
        } else {
            System.out.println("Aida: " + score1);
        }
        
        // Check non-existing
        int score2 = students.getOrDefault("Mira", -1);
        if(score2 == -1) {
            System.out.println("Mira: Not found");
        } else {
            System.out.println("Mira: " + score2);
        }
        
        // Check another existing
        int score3 = students.getOrDefault("Azat", -1);
        if(score3 == -1) {
            System.out.println("Azat: Not found");
        } else {
            System.out.println("Azat: " + score3);
        }
    }
}
