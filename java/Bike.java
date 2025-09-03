import java.io.*;
import java.util.*;

public class Bike {
    int bikeId;
    String bikeModel;
    boolean isAvailable;

    public Bike(int bikeId, String bikeModel){
        this.bikeId = bikeId;
        this.bikeModel = bikeModel;
        this.isAvailable = true;
    }

    public void saveBike() throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter("bikes.txt", true));
        bw.write(bikeId + "," + bikeModel + "," + isAvailable);
        bw.newLine();
        bw.close();
    }

    public static List<String> readBikes() throws IOException {
        List<String> bikes = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader("bikes.txt"));
        String line;
        while((line = br.readLine()) != null){
            if(!line.trim().isEmpty()) bikes.add(line.trim()); // skip empty lines
        }
        br.close();
        return bikes;
    }
}
