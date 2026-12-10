import java.util.Random;
import java.util.Scanner;

public class Bingo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][][] players = new int[4][5][5];
        boolean[][][] marked = new boolean[4][5][5];
        for (int i = 0; i < players.length; i++) {
            generateBingoCard(players[i]);
            printBingoCard(players[i], marked[i], i + 1);
        }
        // game loop
        System.out.println("Welcome to the Bingo Game!");
        int turn = 0;
        while (!checkAllBingo(marked)) {
            System.out.println("Player " + (turn + 1) + "'s turn.");
            System.out.print("Enter your number: ");
            int number = sc.nextInt();
            // if the number is not between 1 and 100, or NaN, ask for a new number
            while (number < 1 || number > 100) {
                System.out.print("Invalid number. Enter a number between 1 and 100: ");
                number = sc.nextInt();
            }
            markNumber(players, marked, number);
            for (int i = 0; i < players.length; i++) {
                printBingoCard(players[i], marked[i], i + 1);
            }

            turn = (turn + 1) % players.length;
        }
        sc.close();

    }

    public static void generateBingoCard(int[][] card) {
        Random random = new Random();
        int[] pool = new int[100];
        for (int i = 0; i < pool.length; i++) {
            pool[i] = i + 1;
        }
        // randomize the array
        for (int i = pool.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            int temp = pool[i];
            pool[i] = pool[j];
            pool[j] = temp;
        }
        // fill the card with random numbers from the pool
        for (int i = 0; i < card.length; i++) {
            for (int j = 0; j < card[i].length; j++) {
                card[i][j] = pool[i * card[i].length + j];
            }
        }

    }

    public static void printBingoCard(int[][] card, boolean[][] marked, int player) {
        System.out.println("Player " + player + "'s Bingo Card:");
        for (int i = 0; i < card.length; i++) {
            for (int j = 0; j < card[i].length; j++) {
                // surround with parenthesis if corresponding marked is true
                if (marked[i][j]) {
                    System.out.print("(" + card[i][j] + ")\t");
                } else {
                    System.out.print(card[i][j] + "\t");
                }
            }
            System.out.println();
        }
        System.out.println();
    }

    public static boolean checkAllBingo(boolean[][][] marked) {
        boolean bingo = false;
        for (int i = 0; i < marked.length; i++) {
            if (checkBingo(marked[i])) {
                System.out.println("Player " + (i + 1) + " has Bingo!");
                bingo = true;
            }
        }
        return bingo;
    }

    public static boolean checkBingo(boolean[][] marked) {
        // check rows
        for (int i = 0; i < marked.length; i++) {
            boolean rowBingo = true;
            for (int j = 0; j < marked[i].length; j++) {
                if (!marked[i][j]) {
                    rowBingo = false;
                    break;
                }
            }
            if (rowBingo) {
                return true;
            }
        }
        // check columns
        for (int j = 0; j < marked[0].length; j++) {
            boolean colBingo = true;
            for (int i = 0; i < marked.length; i++) {
                if (!marked[i][j]) {
                    colBingo = false;
                    break;
                }
            }
            if (colBingo) {
                return true;
            }
        }
        // check diagonals
        boolean diagBingo1 = true;
        boolean diagBingo2 = true;
        for (int i = 0; i < marked.length; i++) {
            if (!marked[i][i]) {
                diagBingo1 = false;
            }
            if (!marked[i][marked[0].length - 1 - i]) {
                diagBingo2 = false;
            }
        }
        if (diagBingo1 || diagBingo2) {
            return true;
        }
        return false;
    }

    public static void markNumber(int[][][] players, boolean[][][] marked, int number) {
        for (int i = 0; i < players.length; i++) {
            for (int j = 0; j < players[i].length; j++) {
                for (int k = 0; k < players[i][j].length; k++) {
                    if (players[i][j][k] == number) {
                        marked[i][j][k] = true;
                    }
                }
            }
        }
    }
}