import java.util.HashMap;

public class Task8 {
    public static void main(String[] args) {
        HashMap<String, Integer> students = new HashMap<>();
        
        students.put("Aida", 85);
        students.put("Azat", 92);
        students.put("Dana", 77);
        
        System.out.println("Before: " + students);
        
        // conditional
        boolean replaced = students.replace("Aida", 85, 86);
        System.out.println("Conditional replace Aida 85->86: " + replaced);
        
        // unconditional 
        Integer oldValue = students.replace("Azat", 95);
        System.out.println("unconditional replace Azat, old value: " + oldValue);
        
        // try  missing key
        Integer oldValue2 = students.replace("Mira", 100);
        if(oldValue2 == null) {
            System.out.println("Mira not found, nothing replaced");
        }
        
        System.out.println("After: " + students);
    }
}