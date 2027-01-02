package Practice;

import java.util.Arrays;

public class MissingNumber {
    public static void main(String[] args) {
        int[] nums = {3, 0, 1, 4, 2, 8, 5, 7, 6};
        System.out.println(find(nums));

    }
    static int find(int[] nums) {
        int n = nums.length;
        int totalSum = n * (n + 1) / 2;
        int initialSum = Arrays.stream(nums).reduce(0, (acc, curr) -> acc + curr);
        return totalSum - initialSum;
    }


}
