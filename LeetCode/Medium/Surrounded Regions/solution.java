class Solution {
    public void solve(char[][] board) {

        int n = board.length;
        int m = board[0].length;

        Deque<int[]> dq = new ArrayDeque<>();

        for(int i = 0; i < n; i += Math.max(1, n-1)){
            for(int j = 0; j < m; j++){
                if(board[i][j] == 'O') {
                    board[i][j] = '$';
                    dq.offer(new int[]{i, j});
                }
            }
        }
        
        for(int j = 0; j < m; j += Math.max(1, m-1)){
            for(int i = 0; i < n; i++){
                if(board[i][j] == 'O') {
                    board[i][j] = '$';
                    dq.offer(new int[]{i, j});
                }
            }
        }

        while(!dq.isEmpty()){
            int[] cell = dq.poll();

            int i = cell[0];
            int j = cell[1];

            if(i > 0 && board[i-1][j] == 'O'){
                board[i-1][j] = '$';
                dq.offer(new int[]{i-1, j});
            }

            if(i<n-1 && board[i+1][j] == 'O'){
                board[i+1][j] = '$';
                dq.offer(new int[]{i+1, j});
            }

            if(j > 0 && board[i][j-1] == 'O'){
                board[i][j-1] = '$';
                dq.offer(new int[]{i, j-1});
            }

            if(j<m-1 && board[i][j+1] == 'O'){
                board[i][j+1] = '$';
                dq.offer(new int[]{i, j+1});
            }
        }

        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(board[i][j] == '$') {
                    board[i][j] = 'O';
                }else if(board[i][j]=='O') board[i][j] = 'X';
            }
        }
        return ;
    }
}