class Solution {
    public int[] findOrder(int n, int[][] p) {
      ArrayList<ArrayList<Integer>>  adj=new ArrayList<>();
        int indegre[]=new int[n];
        for(int i=0;i<n;i++) adj.add(new ArrayList<>());
        for(int i=0;i<p.length;i++){
            int u=p[i][1];
            int v=p[i][0];
            adj.get(u).add(v);
            indegre[v]++;
        }
        Queue<Integer> q=new LinkedList<>();
            for(int i=0;i<adj.size();i++){
                if(indegre[i]==0) q.add(i);
            }
            
        ArrayList<Integer> al=new ArrayList<>();
        while(!q.isEmpty()){
            int cur=q.poll();
            al.add(cur);
            for(int i=0;i<adj.get(cur).size();i++){
                int a=adj.get(cur).get(i);
                 indegre[a]--;
                if(indegre[a]==0){
                    q.add(a);
                }
            }
        }
        if(al.size()!=n) return new int[]{};
    int i=0;
    int arr[]=new int[al.size()];
    for(int x:al) arr[i++]=x;
    return arr;
    }
}