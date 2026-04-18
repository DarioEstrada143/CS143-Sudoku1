import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class SudokuBoard {

    private final int[][] board = new int[9][9];

    public SudokuBoard(File jumble) throws FileNotFoundException {
        Scanner fileScanner = new Scanner(jumble);
        for (int j = 0; j < board.length; j++) {
            String line = fileScanner.nextLine();
            for (int i = 0; i < board[0].length; i++) {
                char c = line.charAt(i);
                if (c == '.') {
                    c = '0';
                }
                board[j][i] = c - '0';
            }
        }
    }

    public String toString() {
        String sBoard = "";
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                sBoard = sBoard + "|" + board[i][j];
            }
            sBoard = sBoard + "|" + "\n";
        }
        return sBoard;
    }
    public static void main(String[] args) throws FileNotFoundException {
      SudokuBoard board = new SudokuBoard(new File("data1.sdk"));
      System.out.println(board);
    }
}