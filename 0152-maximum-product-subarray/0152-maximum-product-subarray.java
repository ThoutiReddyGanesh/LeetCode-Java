/*class Solution {
    public int maxProduct(int[] nums) {
        int max=nums[0];

        for(int i=0;i<nums.length;i++){
            int pro=1;
        for(int j=i;j<nums.length;j++){
          pro*=nums[j];
            max=Math.max(max,pro);
            }
        }
        return max;
    }
}*/
class Solution {
    public int maxProduct(int[] nums) {
int max=Integer.MIN_VALUE;
int pre_prod=1;
for(int i=0;i<nums.length;i++){
    pre_prod*=nums[i];
    max=Math.max(pre_prod,max);
    if(pre_prod==0) pre_prod=1;
}
int suf_prod=1;
for(int i=nums.length-1;i>=0;i--){
    suf_prod*=nums[i];
    max=Math.max(suf_prod,max);
    if(suf_prod==0) suf_prod=1;
}
return max;
}
}