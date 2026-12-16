class Solution {
    public int orangesRotting(int[][] grid) {
      Queue<int[]>q=new LinkedList<>();
      int min=0;
      int fresh=0;
      for(int i=0;i<grid.length;i++){
        for(int j=0;j<grid[0].length;j++){
            if(grid[i][j]==2) q.add(new int[]{i,j});
            else if(grid[i][j]==1) fresh++;
        }
    }
        if(fresh==0) return 0;
        if(q.isEmpty()) return -1;
        int dir[][]={{0,1},{0,-1},{1,0},{-1,0}};
        while(!q.isEmpty()){
            int n=q.size();
            for(int i=0;i<n;i++){
                int cur[]=q.poll();
                for(int d_arr[]:dir){
                    int new_i=cur[0]+d_arr[0];
                    int new_j=cur[1]+d_arr[1];
                    if(new_i>=0 && new_i<grid.length && new_j>=0 && new_j<grid[0].length && grid[new_i][new_j]==1){
                    grid[new_i][new_j]=2;
                    fresh--;
                    q.add(new int[]{new_i,new_j});
                    }
                }  
            }
             min++;
        }
        if(fresh>0) return -1;
    return min-1;
    }
}

