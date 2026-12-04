import java.util.Scanner;
import java.util.Random;
public class TileBlast {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[][] tiles = new int[5][4];
		for (int i = 0; i < tiles.length; i++) {
			for (int j = 0; j < tiles[i].length; j++) {
				tiles[i][j] = 1;
			}
		}
		// create bomb index
		Random random = new Random();
		for(int i=0;i<tiles.length;i++){
			tiles[i][random.nextInt(tiles[i].length)] = 0;
		}

		// gameplay
		for (int i = 0; i < tiles.length; i++) {
			System.out.print("Level "+(i+1)+": ");
			int choice = sc.nextInt();
			sc.nextLine();
			if (choice >= tiles[i].length || choice < 0) {
				System.out.println("Invalid number");
				break;
			} else if (tiles[i][choice]==0) {
				System.out.println("Game Over!");
				break;
			}
			if (i==4){
				System.out.println("Congratulations! You won");
			}
		}
		sc.close();
	}
}
