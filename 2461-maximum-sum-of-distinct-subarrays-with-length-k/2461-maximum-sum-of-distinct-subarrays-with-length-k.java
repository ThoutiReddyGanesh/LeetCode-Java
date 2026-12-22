class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        long max=0,sum=0;
        HashSet<Integer> hs=new HashSet<>();
        int i=0;
        for(int j=0;j<nums.length;j++){
            while(hs.contains(nums[j])){
                hs.remove(nums[i]);
                sum-=nums[i];
                i++;
            }
            hs.add(nums[j]);
            sum+=nums[j];
            if(j-i+1>k){
                hs.remove(nums[i]);
                sum-=nums[i];
                i++;
            }
            if(j-i+1==k)
                max=Math.max(max,sum);
        }
        return max;
    }
}