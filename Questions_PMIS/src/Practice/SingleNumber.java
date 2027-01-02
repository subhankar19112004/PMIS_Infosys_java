package Practice;

public class SingleNumber {
    public static void main(String[] args) {
        int[] nums = {4, 1, 2, 1, 2};
        int result = findSingleNumber(nums);
        System.out.println(result);
    }

    static int findSingleNumber(int[] nums) {
        int singleNumber = 0;
        for(int num : nums) {
            singleNumber ^= num;
        }
        return singleNumber;
    }
}
