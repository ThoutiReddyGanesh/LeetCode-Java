class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int currentsum=nums[0];
        int minsum=nums[0];
        int currentsum2=nums[0];
        int maxsum=nums[0];
        int totalsum=0;
         for(int i=0;i<nums.length;i++){
                totalsum+=nums[i];
            }
        
        for(int i=1;i<nums.length;i++){
            currentsum=Math.min(nums[i],currentsum+nums[i]);
            minsum=Math.min(minsum,currentsum);
            
            currentsum2=Math.max(nums[i],currentsum2+nums[i]);
            maxsum=Math.max(maxsum,currentsum2);
        }
        if(totalsum-minsum==0) return maxsum;
    return Math.max(maxsum,totalsum-minsum); 
   
    }
}