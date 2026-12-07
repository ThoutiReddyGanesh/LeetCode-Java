class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        int arr[]=new int[1001];
        for(int i=0;i<trips.length;i++){
            int inc=trips[i][0];
            int st=trips[i][1];
            int end=trips[i][2];
            arr[st]+=inc;
            arr[end]-=inc;
            }
        int pre_sum=0;
        for(int i=0;i<arr.length;i++){
            pre_sum+=arr[i];
            if(pre_sum>capacity) return false;
        }
       
    return true;
    
}
}
