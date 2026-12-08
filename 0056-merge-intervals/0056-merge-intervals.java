class Solution {
    public int[][] merge(int[][] intervals) {
        ArrayList<int []> al=new ArrayList<>();
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
        int start=intervals[0][0];
        int end=intervals[0][1];
        for(int i=1;i<intervals.length;i++){
            int st=intervals[i][0];
            int en=intervals[i][1];
            if(st<=end){
                if(en>=end) end=en;
            }
            else {
                al.add(new int[]{start,end});
                start=st;
                end=en;
            }
        }
        al.add(new int[]{start,end});
    return al.toArray(new int[al.size()][]);
    }
}