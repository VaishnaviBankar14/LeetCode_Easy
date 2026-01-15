import java.util.HashMap;
import java.util.Map;
import java.util.Arrays;
public class Two_Sum {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }
            map.put(nums[i], i);
        }

        throw new IllegalArgumentException("No match");
    }

    // 🔥 THIS is what lets you run it in VS Code
    public static void main(String[] args) {
        Two_Sum sum = new Two_Sum();

        int[] nums = {2, 7, 11, 15};
        int target = 9;

        int[] result = sum.twoSum(nums, target);
        System.out.println(Arrays.toString(result));
    
}

}

//Time Complexity of O(n) and Space Complexity of O(n)
