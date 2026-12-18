class Solution {
    public int maximumUnits(int[][] bt, int ts) {
        int sum=0;
        Arrays.sort(bt,(a,b)->Integer.compare(b[1],a[1]));
        for(int i=0;i<bt.length;i++){
           if(bt[i][0]<=ts){
            sum+=bt[i][1]*bt[i][0];
            ts-=bt[i][0];
           }
            else{
                sum=sum+ts*bt[i][1];
                return sum;
            }
        }
    return sum;
    }
}
