// Haim Guetta- 209500585  ,Shahar Harel-211869490
import java.util.Scanner;
public class FarmMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the number of cows: ");
        int N =scanner.nextInt();
        Compounds compounds = new Compounds(N);
        SharedResources resources = new SharedResources(N);
        for (int i = 0; i < N; i++) {
            new CowThread(i, resources, compounds).start();
        }
    }
}