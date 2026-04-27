//brute forces the passwords
//tests the 2 files
//times how long the cracking takes

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class PasswordCracker {
    private static final String HASH_FILE = "data/passwords_hash.txt";
    private static final String SALTED_FILE = "data/passwords_salted.txt";

    public void crack(int fileType, int maxLength) {
        try {
            if (fileType == 2) {
                crackHashFile(maxLength);
            } else if (fileType == 3) {
                crackSaltedFile(maxLength);
            } else {
                System.out.println("Invalid file type. Use 2 for hash file or 3 for salted file.");
            }
        } catch (Exception e) {
            System.out.println("Error during cracking: " + e.getMessage());
        }
    }

    private void crackHashFile(int maxLength) throws Exception {
        List<String> lines = Files.readAllLines(Paths.get(HASH_FILE));
        long startTime = System.currentTimeMillis();

        for (String line : lines) {
            String[] parts = line.split(":");
            if (parts.length == 2) {
                String username = parts[0];
                String storedHash = parts[1];
                crackForUser(username, storedHash, null, maxLength);
            }
        }

        long endTime = System.currentTimeMillis();
        System.out.println("Time taken to crack hash file: " + (endTime - startTime) + " ms");
    }

    private void crackSaltedFile(int maxLength) throws Exception {
        List<String> lines = Files.readAllLines(Paths.get(SALTED_FILE));
        long startTime = System.currentTimeMillis();

        for (String line : lines) {
            String[] parts = line.split(":");
            if (parts.length == 3) {
                String username = parts[0];
                String salt = parts[1];
                String storedHash = parts[2];
                crackForUser(username, storedHash, salt, maxLength);
            }
        }

        long endTime = System.currentTimeMillis();
        System.out.println("Time taken to crack salted file: " + (endTime - startTime) + " ms");
    }

    private void crackForUser(String username, String storedHash, String salt, int maxLength) throws Exception {
        for (int len = 1; len <= maxLength; len++) {
            long maxNum = (long) Math.pow(10, len);
            for (long i = 0; i < maxNum; i++) {
                String pwd = String.format("%0" + len + "d", i);
                String hashToCheck;
                if (salt == null) {
                    hashToCheck = PasswordHasher.hash(pwd);
                } else {
                    hashToCheck = PasswordHasher.hash(pwd + salt);
                }
                if (hashToCheck.equals(storedHash)) {
                    System.out.println("Cracked password for " + username + ": " + pwd);
                    return; // Found, no need to continue for this user
                }
            }
        }
        System.out.println("Could not crack password for " + username + " within max length " + maxLength);
    }
}