import java.util.HashMap;

public class Task17 {
    public static void main(String[] args) {
        String[] fruits = {"apple", "banana", "apple", "orange", "banana", "kiwi"};
        HashMap<String, Integer> fruitCount = new HashMap<>();
        
        for(String fruit : fruits) {
            fruitCount.put(fruit, fruitCount.getOrDefault(fruit, 0) + 1);
        }
        
        System.out.println("frequencies:");
        for(String fruit : fruitCount.keySet()) {
            System.out.println(fruit + ": " + fruitCount.get(fruit));
        }
        
        System.out.println("Duplicates found:");
        for(String fruit : fruitCount.keySet()) {
            if(fruitCount.get(fruit) > 1) {
                System.out.println(fruit + " appears " + fruitCount.get(fruit) + " times");
            }
        }
    }
}