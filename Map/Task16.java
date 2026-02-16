import java.util.HashMap;

public class Task16 {
    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        int target = 9;
        
        HashMap<Integer, Integer> map = new HashMap<>();
        boolean found = false;
        
        for(int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            
            if(map.containsKey(complement)) {
                System.out.println("indices: [" + map.get(complement) + ", " + i + "]");
                found = true;
                break;
            }
            
            map.put(nums[i], i);
        }
        
        if(!found) {
            System.out.println("No pair found");
        }
    }
}
