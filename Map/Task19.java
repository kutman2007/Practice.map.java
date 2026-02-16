import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Task19 {
    public static void main(String[] args) {
        HashMap<String, Integer> students = new HashMap<>();
        students.put("Aida", 85);
        students.put("Bob", 45);
        students.put("Azat", 92);
        students.put("John", 50);
        students.put("Dana", 77);
        students.put("Mike", 30);
        
        System.out.println("Before removal: " + students);
        
        Iterator<Map.Entry<String, Integer>> it = students.entrySet().iterator();
        while(it.hasNext()) {
            Map.Entry<String, Integer> entry = it.next();
            if(entry.getValue() < 60) {
                it.remove();
            }
        }
        
        System.out.println("After removing scores < 60: " + students);
    }
}
