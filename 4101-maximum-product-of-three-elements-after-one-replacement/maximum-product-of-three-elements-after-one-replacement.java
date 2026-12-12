class Solution {
    public long maxProduct(int[] nums) {
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        for(int i = 0; i < nums.length; i++){
            if(Math.abs(nums[i]) > first){
                second = first;
                first = Math.abs(nums[i]);
            }
            else if(Math.abs(nums[i]) < first && Math.abs(nums[i]) > second){
                second = Math.abs(nums[i]);
            }
            else if(Math.abs(nums[i]) == first && Math.abs(nums[i]) != second){
                second = Math.abs(nums[i]);
            }
        }
        long product = (long)first * (long)second * 100000;
        return product;
    }
}