class Solution {
    public int largestSumAfterKNegations(int[] nums, int k) {
        int sum=0;
        Arrays.sort(nums);
        for(int i=0;i<nums.length;i++){
            if(nums[i]<0 && k>0){
                nums[i]=-nums[i];
                k--;
            }
        }
        Arrays.sort(nums);
        if(k%2!=0) nums[0]=-nums[0];
        int i=0;
        for(int x:nums) {
            sum+=x;
            i++;
        }
    return sum;   
    }
}