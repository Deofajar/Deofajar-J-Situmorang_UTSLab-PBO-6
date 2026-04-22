package jawaban3;

import java.util.Random;

public class LotreBoard {
    private char[][] board = new char[4][5];
    private boolean[][] revealed = new boolean[4][5];
    private int[][] data = new int[4][5];
    private int kotakTerbuka = 0;

    public LotreBoard() {
        generateBoard();
    }

    public void generateBoard() {
        Random rand = new Random();
        int bomDiletakkan = 0;

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                board[i][j] = '*';
                data[i][j] = 0;
            }
        }

        while (bomDiletakkan < 2) {
            int r = rand.nextInt(4);
            int c = rand.nextInt(5);
            if (data[r][c] == 0) {
                data[r][c] = 1;
                bomDiletakkan++;
            }
        }
    }

    public void displayBoard() {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public boolean guess(int row, int col) {
        if (revealed[row][col]) {
            System.out.println("Kotak telah dibuka sebelumnya!");
            return true;
        }

        revealed[row][col] = true;
        if (data[row][col] == 1) {
            board[row][col] = 'X';
            return false;
        } else {
            board[row][col] = 'O';
            kotakTerbuka++;
            System.out.println("Kotak Aman");
            return true;
        }
    }

    public boolean isWin() {
        return kotakTerbuka == 18;
    }
}