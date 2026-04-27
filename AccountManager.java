//Validates the username and password
//Saves users to all 3 files
//Checks the login against the 3 files

import java.io.*;
import java.nio.file.*;
import java.security.SecureRandom;
import java.util.List;

public class AccountManager {
    private static final String DATA_FOLDER = "data";
    private static final String PLAIN_FILE = DATA_FOLDER + "/passwords_plain.txt";
    private static final String HASH_FILE = DATA_FOLDER + "/passwords_hash.txt";
    private static final String SALTED_FILE = DATA_FOLDER + "/passwords_salted.txt";

    private static final int MAX_PASSWORD_LENGTH = 15;

    public AccountManager() {
        createFilesIfNeeded();
    }

    public void createAccount(String username, String password) {
        if (!isValidUsername(username)) {
            System.out.println("Invalid username. Username must be exactly 10 alphabetic characters.");
            return;
        }

        if (!isValidPassword(password)) {
            System.out.println(" Password must contain only digits and be at most "
                    + MAX_PASSWORD_LENGTH + " characters.");
            return;
        }

        try {
            String hash = PasswordHasher.hash(password);
            String salt = generateOneByteSalt();
            String saltedHash = PasswordHasher.hash(password + salt);

            writeLine(PLAIN_FILE, username + ":" + password);
            writeLine(HASH_FILE, username + ":" + hash);
            writeLine(SALTED_FILE, username + ":" + salt + ":" + saltedHash);

            System.out.println("Account created successfully in all 3 password files.");

        } catch (Exception e) {
            System.out.println("Error creating account: " + e.getMessage());
        }
    }

    public void authenticate(String username, String password) {
        if (!isValidUsername(username)) {
            System.out.println("Invalid username format.");
            return;
        }

        if (!isDigitsOnly(password)) {
            System.out.println("Invalid password format. Password must contain digits only.");
            return;
        }

        //authenticates that it is in the files.
        try {
            boolean plainResult = checkPlain(username, password);
            boolean hashResult = checkHash(username, password);
            boolean saltedResult = checkSalted(username, password);

            System.out.println("\nAuthentication Results:");
            System.out.println("Plaintext file verification: " + (plainResult ? "SUCCESS" : "FAILED"));
            System.out.println("Hash file verification: " + (hashResult ? "SUCCESS" : "FAILED"));
            System.out.println("Salted hash file verification: " + (saltedResult ? "SUCCESS" : "FAILED"));

        } catch (Exception e) {
            System.out.println("Error authenticating: " + e.getMessage());
        }
    }

    private boolean checkPlain(String username, String password) throws IOException {
        List<String> lines = Files.readAllLines(Paths.get(PLAIN_FILE));

        for (String line : lines) {
            String[] parts = line.split(":");
            if (parts.length == 2 && parts[0].equals(username) && parts[1].equals(password)) {
                return true;
            }
        }

        return false;
    }

    private boolean checkHash(String username, String password) throws Exception {
        List<String> lines = Files.readAllLines(Paths.get(HASH_FILE));
        String enteredHash = PasswordHasher.hash(password);

        for (String line : lines) {
            String[] parts = line.split(":");
            if (parts.length == 2 && parts[0].equals(username) && parts[1].equals(enteredHash)) {
                return true;
            }
        }

        return false;
    }

    private boolean checkSalted(String username, String password) throws Exception {
        List<String> lines = Files.readAllLines(Paths.get(SALTED_FILE));

        for (String line : lines) {
            String[] parts = line.split(":");

            if (parts.length == 3 && parts[0].equals(username)) {
                String salt = parts[1];
                String storedHash = parts[2];
                String enteredHash = PasswordHasher.hash(password + salt);

                if (enteredHash.equals(storedHash)) {
                    return true;
                }
            }
        }

        return false;
    }

    private boolean isValidUsername(String username) {
        return username.matches("[A-Za-z]{10}");
    }

    private boolean isValidPassword(String password) {
        return isDigitsOnly(password) && password.length() <= MAX_PASSWORD_LENGTH && password.length() > 0;
    }

    private boolean isDigitsOnly(String password) {
        return password.matches("[0-9]+");
    }

    private String generateOneByteSalt() {
        SecureRandom random = new SecureRandom();
        int salt = random.nextInt(256);
        return String.format("%02x", salt);
    }

    private void writeLine(String fileName, String line) throws IOException {
        Files.write(
                Paths.get(fileName),
                (line + System.lineSeparator()).getBytes(),
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND
        );
    }

    private void createFilesIfNeeded() {
        try {
            Files.createDirectories(Paths.get(DATA_FOLDER));
            Files.createFile(Paths.get(PLAIN_FILE));
        } catch (FileAlreadyExistsException ignored) {
        } catch (IOException e) {
            System.out.println("Error creating plain file: " + e.getMessage());
        }

        //error corrects
        try {
            Files.createFile(Paths.get(HASH_FILE));
        } catch (FileAlreadyExistsException ignored) {
        } catch (IOException e) {
            System.out.println("Error creating hash file: " + e.getMessage());
        }

        try {
            Files.createFile(Paths.get(SALTED_FILE));
        } catch (FileAlreadyExistsException ignored) {
        } catch (IOException e) {
            System.out.println("Error creating salted file: " + e.getMessage());
        }
    }
}