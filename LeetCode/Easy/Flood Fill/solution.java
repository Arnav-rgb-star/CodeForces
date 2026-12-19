class Solution {

    void dfs(int grid[][],int r,int c,int color,int og){

        if(r<0 || r>=grid.length || c<0 || c>=grid[0].length || grid[r][c]!=og) return ;

        grid[r][c]=color;
        dfs(grid,r+1,c,color,og);
        dfs(grid,r-1,c,color,og);
        dfs(grid,r,c+1,color,og);
        dfs(grid,r,c-1,color,og);

        return ;
    }

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        
        if(image[sr][sc]==color) return image;
        dfs(image,sr,sc,color,image[sr][sc]);
        return image;
    }
}