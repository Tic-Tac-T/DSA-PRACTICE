import java.util.HashMap;

public class TwoSum {

    public static void main(String[] args) {

        TwoSum ts = new TwoSum();

        int[] nums = {2, 7, 11, 15};
        int target = 9;

        int[] result = ts.findTwoSum(nums, target);

        if (result == null) {
            System.out.println("No solution found");
        } else {
            System.out.println("Indices: " + result[0] + ", " + result[1]);
        }
    }

    public int[] findTwoSum(int[] nums, int target) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {

            int needed = target - nums[i];

            if (map.containsKey(needed)) {
                return new int[]{map.get(needed), i};
            }

            map.put(nums[i], i);
        }

        return null;
    }
}
