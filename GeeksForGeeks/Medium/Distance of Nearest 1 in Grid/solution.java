class Solution {
    public ArrayList<ArrayList<Integer>> nearest(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        
        Deque<int[]> dq = new ArrayDeque<>();
        
        ArrayList<ArrayList<Integer>> dist = new ArrayList<>();
        
        for(int i=0;i<n;i++){
            dist.add(new ArrayList<>());
            
            for(int j=0;j<m;j++){
                if(grid[i][j]==1) dq.offer(new int[]{i,j});
                dist.get(i).add(0);
            }
        }
        
        while(!dq.isEmpty()){
            int cell[] = dq.pop();
        
            int i = cell[0];
            int j = cell[1];
        
            if(i>0 && grid[i-1][j]==0){
                grid[i-1][j] = -1;
                dist.get(i-1).set(j, 1 + dist.get(i).get(j));
                dq.offer(new int[]{i-1,j});
            }
            if(j>0 && grid[i][j-1]==0){
                grid[i][j-1] = -1;
                dist.get(i).set(j-1, 1 + dist.get(i).get(j));
                dq.offer(new int[]{i,j-1});
            }
        
            if(i<n-1 && grid[i+1][j]==0){
                grid[i+1][j] = -1;
                dist.get(i+1).set(j, 1 + dist.get(i).get(j));
                dq.offer(new int[]{i+1,j});
            }
        
            if(j<m-1 && grid[i][j+1]==0){
                grid[i][j+1] = -1;
                dist.get(i).set(j+1, 1 + dist.get(i).get(j));
                dq.offer(new int[]{i,j+1});
            }
        }
        return dist;
        
    }
}