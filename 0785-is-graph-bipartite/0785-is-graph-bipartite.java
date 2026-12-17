class Solution {
    int ans=1;
    void dfs(ArrayList<ArrayList<Integer>> adj,int vis[],int st,int end){
        if(ans==0) return;
        if(vis[st]!=0){
            if(vis[st]!=end) ans=0; return;
        }
        vis[st]=end;
        for(int i:adj.get(st)) dfs(adj,vis,i,-end); 
    }
    public boolean isBipartite(int[][] graph) {
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<graph.length;i++) adj.add(new ArrayList<>());
        for(int i=0;i<graph.length;i++){
            for(int j:graph[i]){
                adj.get(i).add(j);
            }
        }
        int vis[]=new int[graph.length];
        for(int i=0;i<graph.length;i++){
            if(vis[i]==0) dfs(adj,vis,i,1);
        }
        return ans==1;
    }
}