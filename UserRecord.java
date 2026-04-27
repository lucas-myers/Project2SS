//Stores username, password, hash, salt info

public class UserRecord {
    private String username;
    private String salt;
    private String hash;

    public UserRecord(String username, String salt, String hash) {
        this.username = username;
        this.salt = salt;
        this.hash = hash;
    }

    public String getUsername() {
        return username;
    }

    public String getSalt() {
        return salt;
    }

    public String getHash() {
        return hash;
    }
}