class Solution {
    public boolean validPath(int n, int[][] mat, int s, int d) {
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++)
            adj.add(new ArrayList<>());
        for(int i=0;i<mat.length;i++){
            int u=mat[i][0];
            int v=mat[i][1];
            adj.get(u).add(v);
            adj.get(v).add(u);
            }
        Queue<Integer> q=new LinkedList<>();
         boolean vis[]=new boolean[adj.size()];
         ArrayList<Integer> al=new ArrayList<>();
        q.add(s);
        while(!q.isEmpty()){
            int m=q.poll();
            if(m==d) return true;
            if(vis[m]) continue;
            vis[m]=true;
            al.add(m);
            for(int i:adj.get(m)){
                if(!vis[i]) q.add(i);
            }
        }
    return false;
    }
}