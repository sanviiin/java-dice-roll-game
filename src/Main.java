/* - User and computer both roll a dice.
- Generate random numbers between 1 and 6.
- Whoever gets the higher number wins.*/

import java.util.Scanner;
import java.util.Random;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int userscore = 0;
        int compscore = 0;

        System.out.println("Welcome to Dice roll Game");
        for (int round = 1; round <= 5; round++) {
            System.out.println("enter a number between 1-6");
            int usernum = sc.nextInt();
            if (usernum < 1 || usernum > 6) {
                System.out.println(" invalid numbers");
                round--;
                continue;
            }
            int compnum = newRandom();
            System.out.println("user num: " + usernum);
            System.out.println("comp num:" + compnum);
            if (usernum > compnum) {
                System.out.println("user wins");
                userscore++;
            } else if (usernum < compnum) {
                System.out.println("comp wins");
                compscore++;
            } else {
                System.out.println("tie ");
            }

        }
        System.out.println("userscore: " + userscore);
        System.out.println("compscore: " + compscore);
    }

            private static int newRandom () {
                return new Random().nextInt(6) + 1;
            }
        }
