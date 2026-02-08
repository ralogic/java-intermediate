import java.util.Arrays;

public class HowManyNumberSmaller {

    public static int[] smallerNumbersThanCurrent(int[] nums) {
        int n = nums.length;
        int[] um = new int[n];
        for(int i = 0; i< n;i++){
            for(int j = 0;j<n;j++){
                if(i != j && nums[i] > nums[j]){
                    um[i] += 1;
                }
            }
        }
        // i have to answer this in array [4,0,1,1,3]
        return um;
    }
    static void main() {
        System.out.println("Rahul Sani is the king ");
        int[] nums = {8,1,2,2,3};
        System.out.println((Arrays.toString(smallerNumbersThanCurrent(nums))));
    }
}

