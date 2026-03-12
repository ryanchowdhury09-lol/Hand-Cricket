import java.util.Random;
import java.util.Scanner;
public class HandCricket {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        Random rd = new Random();

        int userScore = 0;
        int compScore = 0;
        int userNum, compNum;
        int userToss;

        System.out.println("************* CRICKET GAME *************");
        System.out.println("\nTOSS TIME!");
        System.out.println("Good Luck mate !!");
        System.out.println("Choose: 1 for Heads, 2 for Tails");

        do {
            System.out.println("");
            System.out.print("Enter your choice: ");
            userToss = sc.nextInt();

            if (userToss < 1 || userToss > 2) {
                System.out.println("Invalid choice! Enter 1 or 2");
            }
        } 
        while (userToss < 1 || userToss > 2);

        int tossResult = rd.nextInt(2) + 1;

        boolean userBatFirst = false;

        if (userToss == tossResult) {

            System.out.println("You won the toss! what have you decided ? ");
            System.out.println("Choose: 1 for Bat, 2 for Bowl");

            int choice;
            do {
                System.out.println("");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();

                if (choice < 1 || choice > 2) {
                    System.out.println("Invalid choice! Enter 1 or 2.");
                }

            } while (choice < 1 || choice > 2);

            if (choice == 1) {
                userBatFirst = true;
            }

        } else {
            System.out.println("Computer won the toss!");
            userBatFirst = rd.nextBoolean();
        }

        
        if (userBatFirst) {

            System.out.println("\nYou are Batting First!");

            while (true) {

                do {
                    System.out.println("");
                    System.out.print("Enter number (1-6): ");
                    userNum = sc.nextInt();

                    if (userNum < 1 || userNum > 6) {
                        System.out.println("Invalid! Enter between 1 and 6.");
                    }

                } while (userNum < 1 || userNum > 6);

                compNum = rd.nextInt(6) + 1;

                System.out.println("Computer: " + compNum);

                if (userNum == compNum) {
                    System.out.println("You are OUT!");
                    break;
                }

                userScore += userNum;
                System.out.println("Your Total Score: " + userScore);
            }

            System.out.println("\nComputer needs " + (userScore + 1) + " runs to win");

            while (true) {

                do {
                    System.out.println("");
                    System.out.print("Enter number (1-6): ");
                    userNum = sc.nextInt();

                    if (userNum < 1 || userNum > 6) {
                        System.out.println("Invalid! Enter between 1 and 6.");
                    }

                } while (userNum < 1 || userNum > 6);

                compNum = rd.nextInt(6) + 1;

                System.out.println("Computer: " + compNum);

                if (userNum == compNum) {
                    System.out.println("Computer OUT !!");
                    break;
                }

                compScore += compNum;
                System.out.println("Computer Score: " + compScore);

                if (compScore > userScore) {
                    break;
                }
            }

        } 
       
        else {

            System.out.println("\nComputer is Batting First !!");

            while (true) {

                do {
                    System.out.println("");
                    System.out.print("Enter number (1-6): ");
                    userNum = sc.nextInt();

                    if (userNum < 1 || userNum > 6) {
                        System.out.println("Invalid! Enter between 1 and 6.");
                    }

                } while (userNum < 1 || userNum > 6);

                compNum = rd.nextInt(6) + 1;

                System.out.println("Computer: " + compNum);

                if (userNum == compNum) {
                    System.out.println("Computer OUT!");
                    break;
                }

                compScore += compNum;
                System.out.println("Computer Total Score: " + compScore);
            }

            System.out.println("\nYou need " + (compScore + 1) + " runs to win");

            while (true) {

                do {
                    System.out.println("");
                    System.out.print("Enter number (1-6): ");
                    userNum = sc.nextInt();

                    if (userNum < 1 || userNum > 6) {
                        System.out.println("Invalid! Enter between 1 and 6.");
                    }

                } while (userNum < 1 || userNum > 6);

                compNum = rd.nextInt(6) + 1;

                System.out.println("Computer: " + compNum);

                if (userNum == compNum) {
                    System.out.println("You are OUT!");
                    break;
                }

                userScore += userNum;
                System.out.println("Your Total Score: " + userScore);

                if (userScore > compScore) {
                    break;
                }
            }
        }
        System.out.println("\n******* RESULT *******");

        if (userScore > compScore) {
            System.out.println("You Win!");
        } else if (compScore > userScore) {
            System.out.println("Computer Wins!");
        } else {
            System.out.println("It's a Tie!!");
        }

        sc.close();
    }
}



