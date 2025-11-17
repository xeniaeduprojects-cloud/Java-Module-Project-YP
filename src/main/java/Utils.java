import java.util.Scanner;

public class Utils {
    public static final int SPEED_LIMIT_LOW_EXCLUDED = 0;
    public static final int SPEED_LIMIT_HIGH_INCLUDED = 250;

    private Utils() {}

    public static Auto getUserAuto(int carNumber) {
        Scanner sc = new Scanner(System.in);

        System.out.printf("Enter the name of the car #%d: ", carNumber);
        String name = sc.nextLine();
        int speed = getAutoSpeed(sc, carNumber);

        return new Auto(name, speed);
    }

    public static int getAutoSpeed(Scanner sc, int carNumber) {
        while (true) {
            System.out.printf("Enter the speed of the car #%d: ", carNumber);

            while (!sc.hasNextInt()) {
                System.out.printf("Speed should be an integer number! "
                        + "Enter the speed of the car #%d: ", carNumber);
                sc.next();
            }
            int speed = sc.nextInt();

            if (speed > SPEED_LIMIT_LOW_EXCLUDED && speed <= SPEED_LIMIT_HIGH_INCLUDED) {
                return speed;
            }
            System.out.printf(
                "Speed should be greater then %d and less or equal then %d!\n",
                SPEED_LIMIT_LOW_EXCLUDED,
                SPEED_LIMIT_HIGH_INCLUDED
            );
        }
    }

    public static void announceWinner(Auto winner) {
        System.out.printf("The winner is: %s!", winner.name());
    }
}
