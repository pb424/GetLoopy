import java.util.Random;
import java.util.Scanner;

public class DieRoller {
    public static void main(String[] args) {

        String userContinue;
        int die1;
        int die2;
        int die3;

        do {

            int roll = 1;
            System.out.println("Roll\t\tDie1\t\tDie2\t\tDie3\t\tSum");
            System.out.println("----------------------------------------------------------");

            do {
                Random random = new Random();
                die1 = random.nextInt(1,7);
                die2 = random.nextInt(1,7);
                die3 = random.nextInt(1,7);
                int dieSum = die1 + die2 + die3;

                System.out.printf("%-4s\t\t%-4s\t\t%-4s\t\t%-4s\t\t%-4s\t\t\n", roll, die1, die2, die3, dieSum);
                roll ++;

            } while (!(die1 == die2 && die2 == die3));

            System.out.print("\nPlay again? Y/N: ");
            Scanner in = new Scanner(System.in);
            userContinue = in.next();

        } while (userContinue.equalsIgnoreCase("Y"));
    }
}