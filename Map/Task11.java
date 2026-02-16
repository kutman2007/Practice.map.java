import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;

public class Task11 {
    public static void main(String[] args) {
        HashMap<String, Integer> students = new HashMap<>();
        
        students.put("Aida", 85);
        students.put("Azat", 92);
        students.put("Dana", 77);
        students.put("Mira", 92);
        students.put("John", 79);
        
        int maxScore = -1;
        ArrayList<String> topStudents = new ArrayList<>();
        
        for(Map.Entry<String, Integer> entry : students.entrySet()) {
            int score = entry.getValue();
            
            if(score > maxScore) {
                maxScore = score;
                topStudents.clear();
                topStudents.add(entry.getKey());
            } else if(score == maxScore) {
                topStudents.add(entry.getKey());
            }
        }
        
        System.out.println("Maximum score: " + maxScore);
        System.out.println("Students with max score: " + topStudents);
    }
}