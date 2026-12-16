class Solution {
    boolean dfs(ArrayList<ArrayList<Integer>> adj,boolean[] vis,int s,int d){
        if(s==d) return true;
        if(vis[s]==false)
         vis[s]=true;
         for(int x:adj.get(s)){
            if(!vis[x])
            if(dfs(adj,vis,x,d)) return true;
            }
        return false;
    }
    public boolean validPath(int n,int[][] mat,int s,int d) {
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++)
            adj.add(new ArrayList<>());
        for(int i=0;i<mat.length;i++){
            int u=mat[i][0];
            int v=mat[i][1];
            adj.get(u).add(v);
            adj.get(v).add(u);
            }
        boolean vis[]=new boolean[adj.size()];
        return dfs(adj,vis,s,d);
    }
}

