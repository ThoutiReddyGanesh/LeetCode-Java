class Solution {
    public void nextPermutation(int[] nums) {
        int idx=-1;
        for(int i=nums.length-1;i>0;i--){
            if(nums[i]>nums[i-1]){
                idx=i-1;
                int v=nums[i-1];
                for(int j=nums.length-1;j>=0;j--){
                    if(nums[j]>v){
                        int temp=nums[j];
                        nums[j]=v;
                        nums[idx]=temp;
                        break;
                    }
                }
                break;
            }
        }
    int j=nums.length-1;
    idx++;
    while(idx<j){
        int temp=nums[j];
        nums[j]=nums[idx];
        nums[idx]=temp;
        idx++;
        j--;
    }
    }
}
                       