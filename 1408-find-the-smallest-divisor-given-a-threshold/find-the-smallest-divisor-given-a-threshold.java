class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int low = 1;
        int high = Integer.MIN_VALUE;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] > high) high = nums[i];
        }

        while(low <= high){
            int mid = low + (high - low)/ 2;
            if(helper(mid, threshold, nums) == 0) low = mid + 1;
            else high = mid - 1;
        }
        return low;
    }
    public static int helper(int mid, int threshold, int nums[]){
        int sum = 0;

        for(int i = 0; i < nums.length; i++){
            sum += Math.ceil((double)nums[i] / mid);

            if(sum > threshold) return 0;
        }
        if(sum <= threshold) return 1;
        
        return -1;
    }
}