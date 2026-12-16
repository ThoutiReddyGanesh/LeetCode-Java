class Solution {
       boolean vis[];
        List<List<Integer>> ans=new ArrayList<>();
    void dfs(int s,ArrayList<ArrayList<Integer>> adj,int d,ArrayList<Integer> al){
        if(vis[s]) return;
            al.add(s);
        if(s==d) ans.add(new ArrayList<>(al));
         vis[s]=true;
         for(int x:adj.get(s)){
            if(!vis[x])
                dfs(x,adj,d,al);
            }
       al.remove(al.size()-1);
       vis[s]=false;
    }
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
         ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
         ArrayList<Integer> al=new ArrayList<>();
        int s=0;
        int d=graph.length-1;
        vis = new boolean[graph.length];
        for(int i=0;i<graph.length;i++)
            adj.add(new ArrayList<>());
        for(int i=0;i<graph.length;i++){
            for(int j=0;j<graph[i].length;j++){
                adj.get(i).add(graph[i][j]);
            }
            }
     
        dfs(s,adj,d,al);
        return ans;
    }
}
