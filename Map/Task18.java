import java.util.HashMap;

public class Task18 {
    public static void main(String[] args) {
        HashMap<String, Integer> map1 = new HashMap<>();
        map1.put("Aida", 85);
        map1.put("Azat", 92);
        map1.put("Dana", 77);
        
        HashMap<String, Integer> map2 = new HashMap<>();
        map2.put("Dana", 77);
        map2.put("Azat", 92);
        map2.put("Aida", 85);
        
        System.out.println("map1: " + map1);
        System.out.println("map2: " + map2);
        System.out.println("map1.equals(map2): " + map1.equals(map2));
        System.out.println("map1 hashcode: " + map1.hashCode());
        System.out.println("map2 hashcode: " + map2.hashCode());
    }
}
