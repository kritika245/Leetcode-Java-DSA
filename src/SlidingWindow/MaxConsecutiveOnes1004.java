package SlidingWindow;

import java.util.Scanner;

public class MaxConsecutiveOnes1004 {
    public static int longestOnes(int[] nums, int k) {
        int left=0;
        int zerocount=0;
        int maxlen=0;
        for(int right=0;right<nums.length;right++){
            if(nums[right]==0){
                zerocount++;
            }
            if(zerocount>k){
                if(nums[left]==0){
                    zerocount--;
                }
                left++;
            }
            maxlen=Math.max(maxlen,right-left+1);
        }
        return maxlen;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        int k = sc.nextInt();
        int result = longestOnes(nums,k);
        System.out.println(result);
    }
}
