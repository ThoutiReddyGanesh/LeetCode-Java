class Solution {
    public int findMinArrowShots(int[][] points) {
        Arrays.sort(points,(a,b)->Integer.compare(a[0],b[0]));

        int c=1;
        int end=points[0][1];
        for(int i=0;i<points.length;i++){
            int st=points[i][0];
            int en=points[i][1];
            if(st<=end){
                if(en<end)
                    end=en;
            }
            else{
                c++;
                end=en;
            }
        }
     return c;
    }
}