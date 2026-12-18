class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int indegre[]=new int[graph.length];
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<graph.length;i++) adj.add(new ArrayList<>());
        for(int i=0;i<graph.length;i++){
            for(int j=0;j<graph[i].length;j++){
                int v=graph[i][j];
                adj.get(v).add(i);
                indegre[i]++;
            }
        }
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<graph.length;i++){
            if(indegre[i]==0) q.add(i);
        }
        ArrayList<Integer> al =new ArrayList<>();
        while(!q.isEmpty()){
            int cur=q.poll();
            al.add(cur);
            for(int i=0;i<adj.get(cur).size();i++){
                int a=adj.get(cur).get(i);
                indegre[a]--;
                if(indegre[a]==0) q.add(a);
            }
        }
    Collections.sort(al);  
    return al;
    }
}