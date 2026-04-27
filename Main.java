//shows menu
//creates account
//authenticates
//runs cracker options after

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        AccountManager manager = new AccountManager();
        PasswordCracker cracker = new PasswordCracker();
        Scanner input = new Scanner(System.in);

        while (true) {

            System.out.println("1. Create Account");
            System.out.println("2. Authenticate");
            System.out.println("3. Crack Password File");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            String choice = input.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Enter username that is exactly 10 characters: ");
                    String newUser = input.nextLine();

                    System.out.print("Enter a numeric password: ");
                    String newPass = input.nextLine();

                    manager.createAccount(newUser, newPass);
                    break;

                case "2":
                    System.out.print("Enter username: ");
                    String username = input.nextLine();

                    System.out.print("Enter password: ");
                    String password = input.nextLine();

                    manager.authenticate(username, password);
                    break;

                case "3":
                    System.out.print("Enter file type to crack, 2(hash) or 3(salt + hash)): ");
                    int fileType = Integer.parseInt(input.nextLine());

                    System.out.print("Enter max password length: ");
                    int maxLength = Integer.parseInt(input.nextLine());

                    cracker.crack(fileType, maxLength);
                    break;

                case "4":
                    System.out.println("Exiting the program.");
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}
