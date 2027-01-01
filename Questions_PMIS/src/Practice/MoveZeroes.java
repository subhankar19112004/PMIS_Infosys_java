package Practice;

public class MoveZeroes {
    public static void main(String[] args) {
        int[] nums = {0, 1, 0, 3, 12};
        int n = nums.length;
        int x = 0;
        for(int i = 0; i < n; i++) {
            if(nums[i] != 0) {
                nums[x] = nums[i];
                ++x;
            }
        }
        while(x < n) {
            nums[x] = 0;
            ++x;
        }
        for (int num : nums) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}
