import java.util.Scanner;

public class ProgChallenge4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter exam score 1: ");
        int s1 = input.nextInt();
        System.out.print("Enter exam score 2: ");
        int s2 = input.nextInt();
        System.out.print("Enter exam score 3: ");
        int s3 = input.nextInt();

        double avg = (double)(s1 + s2 + s3) / 3;  // cast to double
        char grade;

        if (avg >= 90) grade = 'A';
        else if (avg >= 80) grade = 'B';
        else if (avg >= 70) grade = 'C';
        else if (avg >= 60) grade = 'D';
        else grade = 'F';

        System.out.printf("Average = %.1f, Letter Grade = %c%n", avg, grade);
    }
}