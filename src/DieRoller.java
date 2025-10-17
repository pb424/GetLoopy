import java.util.Random;
import java.util.Scanner;

public class DieRoller {
    public static void main(String[] args) {

        String userContinue;
        int randomNumber1;
        int randomNumber2;
        int randomNumber3;

        do {

            int roll = 1;
            System.out.println("Roll\t\tDie1\t\tDie2\t\tDie3\t\tSum");
            System.out.println("----------------------------------------------------------");

            do {
                Random random = new Random();
                randomNumber1 = random.nextInt(1,7);
                randomNumber2 = random.nextInt(1,7);
                randomNumber3 = random.nextInt(1,7);
                int randomSum = randomNumber1 + randomNumber2 + randomNumber3;

                System.out.printf("%-4s\t\t%-4s\t\t%-4s\t\t%-4s\t\t%-4s\t\t\n", roll, randomNumber1, randomNumber2, randomNumber3, randomSum);
                roll ++;

            } while (!(randomNumber1 == randomNumber2 && randomNumber2 == randomNumber3));

            System.out.print("\nPlay again? Y/N: ");
            Scanner in = new Scanner(System.in);
            userContinue = in.next();

        } while (userContinue.equalsIgnoreCase("Y"));
    }
}