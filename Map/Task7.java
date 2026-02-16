import java.util.HashMap;

public class Task7 {
    public static void main(String[] args) {
        HashMap<String, Integer> students = new HashMap<>();
        
        students.put("Aida", 85);
        students.put("Azat", 92);
        students.put("Dana", 77);
        
        System.out.println("Before: " + students);
        
        // try  on existing key
        Integer result1 = students.putIfAbsent("Aida", 90);
        if(result1 == null) {
            System.out.println("Aida was not in map, added with 90");
        } else {
            System.out.println("Aida already had: " + result1 + ", kept old value");
        }
        
        // try on new key
        Integer result2 = students.putIfAbsent("Mira", 88);
        if(result2 == null) {
            System.out.println("Mira was not in map, added with 88");
        } else {
            System.out.println("Mira already had: " + result2);
        }
        
        System.out.println("After: " + students);
    }
}