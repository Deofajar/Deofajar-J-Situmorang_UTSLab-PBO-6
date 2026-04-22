package jawaban3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LotreBoard game = new LotreBoard();
        boolean gameOver = false;

        System.out.println("Welcome to E-Lottery Gosok");
        game.displayBoard();

        while (!gameOver) {
            System.out.print("\nMasukkan tebakan anda (baris dan kolom): ");
            int r = sc.nextInt();
            int c = sc.nextInt();

            if (r < 0 || r > 3 || c < 0 || c > 4) {
                System.out.println("Koordinat di luar jangkauan (Baris 0-3, Kolom 0-4)!");
                continue;
            }

            if (!game.guess(r, c)) {
                System.out.println("BOOM! Anda menemukan bom! Permainan berakhir.");
                game.displayBoard();
                gameOver = true;
            } else {
                if (game.isWin()) {
                    System.out.println("Selamat anda menang!");
                    game.displayBoard();
                    gameOver = true;
                } else {
                    game.displayBoard();
                }
            }
        }
        System.out.println("#SemangatIKLC");
    }
}