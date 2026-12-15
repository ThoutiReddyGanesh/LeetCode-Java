class Solution {
    void dfs2(ArrayList<ArrayList<Integer>> adj,ArrayList<Integer> al,boolean vis[],int st){
        if(vis[st]) return;
        vis[st]=true;
        al.add(st);
        for(int i:adj.get(st)){
            if(!vis[i])
                dfs2(adj,al,vis,i);
        }
    }
    public int findCircleNum(int[][] mat) {
        int n=mat.length;
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++)
            adj.add(new ArrayList<>());
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(mat[i][j]==1)
                    adj.get(i).add(j);
                }
            }
        int c=0;
        ArrayList<Integer> al=new ArrayList<>();
        if(adj.size()==0) return c;
        boolean vis[]=new boolean[adj.size()];
        for(int i=0;i<adj.size();i++){
            if(vis[i]==false){
                c++;
           dfs2(adj,al,vis,i);
            }
        }
        return c;
    }
}