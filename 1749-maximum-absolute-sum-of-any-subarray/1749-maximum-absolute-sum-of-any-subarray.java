class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int currentsum=nums[0];
        int minsum=nums[0];
        int currentsum2=nums[0];
        int maxsum=nums[0];
        int totalsum=nums[0];
       for(int i=1;i<nums.length;i++){
            totalsum+=nums[i];
            currentsum=Math.min(nums[i],currentsum+nums[i]);
            minsum=Math.min(minsum,currentsum);
            currentsum2=Math.max(nums[i],currentsum2+nums[i]);
            maxsum=Math.max(maxsum,currentsum2);
        }
        return Math.max(maxsum,Math.abs(minsum));
    }
}