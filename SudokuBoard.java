import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.io.*;

public class SudokuBoard {

    private final int[][] board;

    public SudokuBoard(String jumble) throws FileNotFoundException {
      board = new int[9][9];
      Scanner console = new Scanner(new File(jumble));
      
      for (int j = 0; j < board.length; j++) {
          String line = console.nextLine();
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
    String divider = "----------------------";

    for (int i = 0; i < board.length; i++) {
        if (i % 3 == 0) {
            sBoard = sBoard + divider + "\n";
        }

        for (int j = 0; j < board[0].length; j++) {
            if (j % 3 == 0) {
                sBoard = sBoard + "|";
            }

            sBoard = sBoard + board[i][j] + " ";
        }

        sBoard = sBoard + "|" + "\n";
    }

    sBoard = sBoard + divider;
    return sBoard;
    }
}