class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        int arr[]=new int[n+1];
        for(int x[]:bookings){
            int st=x[0];
            int end=x[1];
            int val=x[2];
            arr[st-1]+=val;
            arr[end]-=val;
        }
        int sum=0;
        for(int i=0;i<n;i++){
            sum+=arr[i];
            arr[i]=sum;
        }
        int ans[]=new int[n];
        for(int i=0;i<n;i++){
            ans[i]=arr[i];
        }
        return ans;
    }
}