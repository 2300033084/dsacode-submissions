class Solution {
    public static int bfs(int grid[][],boolean visited[][],int n,int m,int i,int j)
    {
        //int maxArea=0;
        int area=0;
        Queue<int[]>q=new ArrayDeque<>();
        visited[i][j]=true;

        q.add(new int[]{i,j});

        int dr[]=new int[]{1,-1,0,0};
        int dc[]=new int[]{0,0,1,-1};

        while(!q.isEmpty())
        {
            int curr[]=q.poll();
            int x=curr[0];
            int y=curr[1];
            for(int k=0;k<4;k++)
            {
                int nx=x+dr[k];
                int ny=y+dc[k];
                if(nx>=0 && ny>=0 && nx<n && ny<m && visited[nx][ny]==false && grid[nx][ny]==1)
                {
                    q.add(new int[]{nx,ny});
                    visited[nx][ny]=true;
                }
            }
            area++;
        }
        return area;
    }
    public int maxAreaOfIsland(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;

        boolean visited[][] =new boolean[n][m];
        
        int maxArea=0;

        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                if(grid[i][j]==1 && visited[i][j]==false)
                {
                    int area=bfs(grid,visited,n,m,i,j);
                    if(area>maxArea)
                    {
                        maxArea=area;
                    }
                }
            }
        }
        return maxArea;
        
    }
}