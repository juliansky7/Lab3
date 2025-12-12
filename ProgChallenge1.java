import java.util.Scanner;

public class ProgChallenge1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number between 1 and 3: ");
        int num = input.nextInt();

        switch (num) {
            case 1:
                System.out.println("You entered ONE.");
                break;
            case 2:
                System.out.println("You entered TWO.");
                break;
            case 3:
                System.out.println("You entered THREE.");
                break;
            default:
                System.out.println("Invalid input. Please enter a number between 1 and 3.");
        }
    }
}
