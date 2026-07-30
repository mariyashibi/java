import java.util.Scanner;

public class Sports {
    int sportsScore;

    public void getSportsData() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Sports Score: ");
        sportsScore = sc.nextInt();
    }

    public void displaySportsData() {
        System.out.println("Sports Score: " + sportsScore);
    }
}