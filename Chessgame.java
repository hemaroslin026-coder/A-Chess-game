import java.util.Scanner;

public class Chessgame {

    static char[][] board = {
        {'r','n','b','q','k','b','n','r'},
        {'p','p','p','p','p','p','p','p'},
        {'.','.','.','.','.','.','.','.'},
        {'.','.','.','.','.','.','.','.'},
        {'.','.','.','.','.','.','.','.'},
        {'.','.','.','.','.','.','.','.'},
        {'P','P','P','P','P','P','P','P'},
        {'R','N','B','Q','K','B','N','R'}
    };

    static void displayBoard() {
        for (int i = 0; i < 8; i++) {
            System.out.print((8 - i) + " ");

            for (int j = 0; j < 8; j++) {
                System.out.print(board[i][j] + " ");
            }

            System.out.println();
        }

        System.out.println(" a b c d e f g h");
    }

    static void move(String from, String to) {

        int fromCol = from.charAt(0) - 'a';
        int fromRow = 8 - (from.charAt(1) - '0');

        int toCol = to.charAt(0) - 'a';
        int toRow = 8 - (to.charAt(1) - '0');

        board[toRow][toCol] = board[fromRow][fromCol];
        board[fromRow][fromCol] = '.';
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Initial Board:");
        displayBoard();

        System.out.print("\nWhite Move (e.g. e2 e4): ");
        String from = sc.next();
        String to = sc.next();

        move(from, to);

        System.out.println("\nBoard After White Move:");
        displayBoard();

        System.out.print("\nBlack Move (e.g. e7 e5): ");
        from = sc.next();
        to = sc.next();

        move(from, to);

        System.out.println("\nFinal Board:");
        displayBoard();

        sc.close();
    }
}