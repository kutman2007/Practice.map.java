import java.util.HashMap;
import java.util.ArrayList;
// import java.util.List;

public class Task21 {
    public static void main(String[] args) {
        HashMap<String, Integer> studentScores = new HashMap<>();
        studentScores.put("Aida", 85);
        studentScores.put("Azat", 92);
        studentScores.put("Dana", 85);
        studentScores.put("Mira", 92);
        studentScores.put("John", 77);
        studentScores.put("Bob", 85);
        
        System.out.println("original (student > score): " + studentScores);
        
    
        HashMap<Integer, ArrayList<String>> scoreToStudents = new HashMap<>();
        
        for(String name : studentScores.keySet()) {
            int score = studentScores.get(name);
            
            if(!scoreToStudents.containsKey(score)) {
                scoreToStudents.put(score, new ArrayList<>());
            }
            scoreToStudents.get(score).add(name);
        }
        
        System.out.println("inverted (score > students):");
        for(Integer score : scoreToStudents.keySet()) {
            System.out.println(score + " > " + scoreToStudents.get(score));
        }
    }
}