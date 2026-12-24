class Solution {
    public static void dfs(char grid[][],boolean visited[][],int n,int m,int i,int j)
    {
        Queue<int[]>q=new ArrayDeque<>();
        int dr[]=new int[]{1,-1,0,0};
        int dc[]=new int[]{0,0,1,-1};
        q.add(new int[]{i,j});
        visited[i][j]=true;
        while(!q.isEmpty())
        {
            int curr[]=q.poll();
            int x=curr[0];
            int y=curr[1];
            for(int k=0;k<4;k++)
            {
                int nx=x+dr[k];
                int ny=y+dc[k];
                if(nx>=0 && ny>=0 && nx<n && ny<m && visited[nx][ny]==false && grid[nx][ny]=='1')
                {
                    q.add(new int[]{nx,ny});
                    visited[nx][ny]=true;
                }
            }
        }
    }
    public int numIslands(char[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        boolean visited[][]=new boolean[n][m];
        //Queue<int[]>q=new Deque<>();
        int ans=0;
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
               
                if(!visited[i][j] && grid[i][j]=='1')
                {
                    dfs(grid,visited,n,m,i,j);
                    ans++;
                }
                
            }
        }
        return ans;
    }
}