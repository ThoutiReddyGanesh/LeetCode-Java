class Solution {
    public int latestTimeCatchTheBus(int[] b, int[] p, int co) {
        int me=0;
        Arrays.sort(b);
        Arrays.sort(p);
        int i=0;
        int j=0;
        while(i<b.length){
             int c=co;
            while(j<p.length && p[j]<=b[i] && c>0){
            c--;
            j++;
            }
        if(i==b.length-1){
            if(c>0) me=b[i];
        else me=p[j-1]-1; 
        }
        i++; 
        }
        for(int x=p.length-1;x>=0;x--){
            if(me==p[x]) me--;
        }
    return me;
    }
}
        