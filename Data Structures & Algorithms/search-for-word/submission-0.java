class Solution {
    public boolean exist(char[][] board, String word) {

        int rows = board.length;
        int cols = board[0].length;

        boolean[][] visited = new boolean[rows][cols];

        for(int i = 0; i<rows; i++){
            for(int j = 0; j<cols; j++){

                if(dfs(board, 0, i, j, word, visited)){
                    return true;
                }
            }
        }

        return false;
        
    }

    public boolean dfs(char[][] board, int index, int row, int col, String word, boolean[][] visited){

        if(index == word.length()){
            return true;
        }

        if(row < 0 || col < 0 ||
            row > board.length -1 || col > board[0].length - 1 ||
            visited[row][col] ||
            board[row][col] != word.charAt(index) 
        ){
            return false;
        }

        visited[row][col] = true;

        boolean found =
            (dfs(board, index + 1, row - 1, col, word, visited) || 
            dfs(board, index + 1, row + 1, col, word, visited) ||
            dfs(board, index + 1, row, col + 1 , word, visited) ||
            dfs(board, index + 1, row, col - 1 , word, visited));

        visited[row][col] = false;

        return found;

    }
}
