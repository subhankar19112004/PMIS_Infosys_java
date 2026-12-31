package Practice;

import java.util.Arrays;

public class MergeSortedArrays {
    public static void main(String[] args) {

        int[] nums1 = {1,2,3,4,5,6,7,8,9,0,0,0,0,0,0,0,0,0,0};
        int[] nums2 = {10,11,12,13,14,15,16,17,18,19};

        int m = 9;
        int n = nums2.length;

        int[] n1Copy = new int[m];

        System.arraycopy(nums1, 0, n1Copy, 0, m);

        int p1 = 0, p2 = 0;

        for(int i = 0; i < m + n; i++) {

            if(p2 >= n || (p1 < m && n1Copy[p1] <= nums2[p2])) {
                nums1[i] = n1Copy[p1++];
            } else {
                nums1[i] = nums2[p2++];
            }
        }

        System.out.println(Arrays.toString(nums1));
    }
}