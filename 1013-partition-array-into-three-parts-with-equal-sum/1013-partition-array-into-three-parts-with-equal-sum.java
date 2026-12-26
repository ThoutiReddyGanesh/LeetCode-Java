class Solution {
    public boolean canThreePartsEqualSum(int[] arr) {
        int sum=0;
        int z=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            if(arr[i]==0)z++;
        }
        if(z==arr.length) return true;
        if(sum%3!=0) return false;
        int temp=sum/3;
        int i=0;
        int dum=0;
        int c=0;
        while(i<arr.length){
            dum+=arr[i];
            if(dum==temp){
                c++;
                dum=0;
            }
            i++;
        }
        if(c>=3) return true;
    return false;
    }
}