import java.io.*;

public class User {
    int userId;
    String userName;

    public User(int userId, String userName){
        this.userId = userId;
        this.userName = userName;
    }

    public void saveUser() throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter("users.txt", true));
        bw.write(userId + "," + userName);
        bw.newLine();
        bw.close();
    }
}
