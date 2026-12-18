class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        int c=0;
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
        int start=intervals[0][0];
        int end=intervals[0][1];
        for(int i=1;i<intervals.length;i++){
            int st=intervals[i][0];
            int en=intervals[i][1];
            if(st<end){
                c++;
                if(en<end){
                    start=st;
                    end=en;
                }
            }
            else {
            start=st;
            end=en;
            }
        }
    return c;
    }
}