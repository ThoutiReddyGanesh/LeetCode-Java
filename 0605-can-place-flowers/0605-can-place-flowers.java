
class Solution {
    public boolean canPlaceFlowers(int[] f, int n) {
        int i=1;
        if(n==0) return true;
        if(f.length==1){
            if(f[0]==0) n--;
            if(n==0) return true;
            else return false;
        }
        if(f[0]==0 && f[1]==0){
            f[0]=1;
            n--;
        }
        while(i<f.length-1){
            if(n==0) return true;
            if(f[i-1]==0 && f[i]!=1 && f[i+1]==0){
                f[i]=1;
                n--;
                i++;
            }
            else i++;
        }
        if(n>0 && f[f.length-1]==0 && f[f.length-2]==0) n--;
        if(n==0) return true;
        else return false;
    }
}
