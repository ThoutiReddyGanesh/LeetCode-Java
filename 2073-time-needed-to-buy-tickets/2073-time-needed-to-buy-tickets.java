class Solution {
    public int timeRequiredToBuy(int[] t, int k) {
        Queue<Integer> q=new LinkedList<>();
        int c=0;
        for(int i=0;i<t.length;i++){
            q.add(i);
        }
        while(!q.isEmpty()){
            int a=q.poll();
            t[a]--;
            c++;
            if(t[a]!=0) q.add(a);
            if(a==k&& t[a]==0) return c;
        }
    return 0;
    }
}