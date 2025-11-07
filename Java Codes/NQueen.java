import java.util.*;

public class NQueen {

    public void helper(char[][] board, List<List<String>> allBoards, int col) {
        if (col == board.length) {
            saveNewBoard(board, allBoards);
            return;
        }

        for (int row = 0; row < board.length; row++) {
            if (isSafe(row, col, board)) {
                board[row][col] = 'Q';
                helper(board, allBoards, col + 1);
                board[row][col] = '.';
            }
        }
    }

    public boolean isSafe(int row, int col, char[][] board) {
        int n = board.length;

        // Horizontal
        for (int j = 0; j < n; j++) {
            if (board[row][j] == 'Q') return false;
        }

        // Vertical
        for (int i = 0; i < n; i++) {
            if (board[i][col] == 'Q') return false;
        }

        // Upper left diagonal
        for (int r = row, c = col; r >= 0 && c >= 0; r--, c--) {
            if (board[r][c] == 'Q') return false;
        }

        // Upper right diagonal
        for (int r = row, c = col; r >= 0 && c < n; r--, c++) {
            if (board[r][c] == 'Q') return false;
        }

        // Lower left diagonal
        for (int r = row, c = col; r < n && c >= 0; r++, c--) {
            if (board[r][c] == 'Q') return false;
        }

        // Lower right diagonal
        for (int r = row, c = col; r < n && c < n; r++, c++) {
            if (board[r][c] == 'Q') return false;
        }

        return true;
    }

    public void saveNewBoard(char[][] board, List<List<String>> allBoards) {
        List<String> newBoard = new ArrayList<>();

        for (int i = 0; i < board.length; i++) {
            StringBuilder row = new StringBuilder();
            for (int j = 0; j < board[0].length; j++) {
                row.append(board[i][j]);
            }
            newBoard.add(row.toString());
        }

        allBoards.add(newBoard);
    }

    public List<List<String>> solveNQueens(int n) {
        List<List<String>> allBoards = new ArrayList<>();
        char[][] board = new char[n][n];

        // Initialize board with '.'
        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }

        helper(board, allBoards, 0);
        return allBoards;
    }

    public static void main(String[] args) {
        NQueen solver = new NQueen();
        List<List<String>> result = solver.solveNQueens(4);

        for (List<String> board : result) {
            for (String row : board) {
                System.out.println(row);
            }
            System.out.println();
        }
    }
}
