class Solution {
    int parent[];
    int ans=0;
    int find(int x){
        if(x==parent[x]) return x;
        return find(parent[x]);
    }
    void union(int x,int y,int i){
        int rootx=find(x);
        int rooty=find(y);
        if(rootx!=rooty){
            parent[rooty]=x;
        }
        else ans=i;
    }
    public int[] findRedundantConnection(int[][] edges){
        int n=edges.length;
        parent=new int[n+1];
        for(int i=0;i<n+1;i++){
            parent[i]=i;
        }
        for(int i=0;i<n;i++){
            int x=edges[i][0];
            int y=edges[i][1];
            union(x,y,i);
        }
        return edges[ans];
    }
}