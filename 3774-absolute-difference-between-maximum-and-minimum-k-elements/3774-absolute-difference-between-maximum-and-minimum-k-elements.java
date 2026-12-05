class Solution {
    public int absDifference(int[] nums, int k) {
        Arrays.sort(nums);
        int sum=0;
        int dum=0;
        for(int i=0;i<k;i++){
            sum+=nums[i];
            dum+=nums[nums.length-1-i];
      
       }
    return Math.abs(sum-dum);
    }
}