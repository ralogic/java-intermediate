import java.util.*;

public class TwoSum {
    public int[] twoSum(int[] nums, int target) {
        int[] count = new int[2];
        int n = nums.length;
        for(int i =0;i<n;i++){
            int Number = target - nums[i];
            for(int j =0;j<n;j++){
                if(Number == nums[j]){
                    count[0] = j;
                    count[1] = i;
                }
            }

        }
        return count;
    }

    public static void main(String[] args) {
        TwoSum solution = new TwoSum();
        int[] nums = {3,2,4};
        int target = 6;
        int[] result = solution.twoSum(nums, target);
        System.out.println(Arrays.toString(result));
    }
}