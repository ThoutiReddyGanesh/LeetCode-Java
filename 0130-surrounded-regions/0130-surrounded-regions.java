class Solution {
    void dfs(int i,int j,char mat[][]){
        if(i<0 || j<0 || i>=mat.length || j>=mat[0].length || mat[i][j]!='O') return;
        mat[i][j]='S';
        dfs(i+1,j,mat);
        dfs(i-1,j,mat);
        dfs(i,j+1,mat);
        dfs(i,j-1,mat);

    }
    public void solve(char[][] mat) {
        int m=mat.length;
        int n=mat[0].length;
        for(int i=0;i<m;i++){
            dfs(i,0,mat);
            dfs(i,n-1,mat);
        }
        for(int j=0;j<n;j++){
            dfs(0,j,mat);
            dfs(m-1,j,mat);
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(mat[i][j]=='O') mat[i][j]='X';
                else if(mat[i][j]=='S') mat[i][j]='O';
            }
        }  
    }
}