import java.util.Scanner;
import java.util.Random;
public class TileBlast {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[][] tiles = new int[5][3];
		int[] choices = new int[5];
		// set choices to -1 initially
		for (int i = 0; i < choices.length; i++) {
			choices[i] = -1;
		}
		for (int i = 0; i < tiles.length; i++) {
			for (int j = 0; j < tiles[i].length; j++) {
				tiles[i][j] = 1;
			}
		}
		// create bomb index
		Random random = new Random();
		for(int i=0;i<tiles.length;i++){
			int r = random.nextInt(tiles[i].length);
			tiles[i][r] = 0;
			// System.out.println(r);

		}

		System.out.println("--- Tile Blast Gambler ---");
		// show boxes first
		for (int i = 0; i < tiles.length; i++) {
			printBox(tiles[i], true, -1);
		}
		System.out.println("Chose a safe tile to advance to next level.");
		System.out.println("Tile count starts from 0.");
		// gameplay
		for (int i = 0; i < tiles.length; i++) {
			System.out.print("Level "+(i+1)+": ");
			int choice = sc.nextInt();
			choices[i] = choice;
			sc.nextLine();
			while (choice >= tiles[i].length || choice < 0) {
				System.out.print("Invalid choice (Enter between 0 and "+(tiles[i].length-1)+"): ");
				choices[i] = choice = sc.nextInt();
			}
			if (tiles[i][choice]==0) {
				System.out.println("Game Over! You stepped on a bomb.");
				System.out.println("The hidden bombs were:");
				for (int j = 0; j < tiles.length; j++) {
					printBox(tiles[j], false, choices[j]);
				}
				break;
			}
			// display box
			for (int j = 0; j < tiles.length; j++) {
				if (j<=i) {
					printBox(tiles[j], false, choices[j]);
				} else {
					printBox(tiles[j], true, -1);
				}
			}
			if (i==4){
				System.out.println("Congratulations! You won");
			}
		}
		sc.close();
	}
	public static void printBox(int[] row, boolean hidden, int choice){
		System.out.println("-------------");
		System.out.print("| ");
		for (int i = 0; i < row.length; i++) {
			String marker = " ";
			if (hidden) {
				marker = " ";
			} else {
				if (i==choice && row[i]==0) {
					marker = "X";
				} else if (i==choice) {
					marker = "*";
				} else if (row[i]==0) {
					marker = "O";
				}
			}
			System.out.print(marker + " | ");
		}
		System.out.println();
		System.out.println("-------------");
	}
}
