class Solution {
    void dfs2(List<List<Integer>> adj,ArrayList<Integer> al,boolean vis[],int st){
        if(vis[st]) return;
        vis[st]=true;
        al.add(st);
        for(int i:adj.get(st)){
            if(!vis[i])
                dfs2(adj,al,vis,i);
        }
    }
    public boolean canVisitAllRooms(List<List<Integer>> adj) {
        int c=0;
        ArrayList<Integer> al=new ArrayList<>();
        boolean vis[]=new boolean[adj.size()];
        for(int i=0;i<adj.size();i++){
            if(vis[i]==false){
                c++;
           dfs2(adj,al,vis,i);
            }
        }
        if(c>1) return false;
    return true;
    }
}