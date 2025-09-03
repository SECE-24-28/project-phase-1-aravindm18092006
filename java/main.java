import java.io.*;
import java.util.*;

public class main {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws Exception {
        while(true){
            System.out.println("\n1.Add User\n2.Add Bike\n3.Rent Bike\n4.Return Bike\n5.View Users\n6.View Bikes\n7.Exit\nEnter your choice:");
            int choice = sc.nextInt(); sc.nextLine();
            switch(choice){
                case 1: addUser(); break;
                case 2: addBike(); break;
                case 3: rentBike(); break;
                case 4: returnBike(); break;
                case 5: viewUsers(); break;
                case 6: viewBikes(); break;
                case 7: System.exit(0);
            }
        }
    }

    static void addUser() throws Exception {
        System.out.print("Enter User ID: "); int id = sc.nextInt(); sc.nextLine();
        System.out.print("Enter Name: "); String name = sc.nextLine();
        User u = new User(id,name); 
        u.saveUser();
        System.out.println("User added.");
    }

    static void addBike() throws Exception {
        System.out.print("Enter Bike ID: "); int id = sc.nextInt(); sc.nextLine();
        System.out.print("Enter Bike Model: "); String model = sc.nextLine();
        Bike b = new Bike(id,model); 
        b.saveBike();
        System.out.println("Bike added.");
    }

    static void viewUsers() throws Exception {
        BufferedReader br = new BufferedReader(new FileReader("users.txt"));
        System.out.println("\nUsers:");
        String line; 
        while((line=br.readLine())!=null){
            if(!line.trim().isEmpty()) System.out.println(line.trim());
        }
        br.close();
    }

    static void viewBikes() throws Exception {
        List<String> bikes = Bike.readBikes();
        System.out.println("\nBikes:");
        for(String b : bikes) System.out.println(b);
    }

    static void rentBike() throws Exception {
        System.out.print("Enter User ID: "); int userId = sc.nextInt();
        System.out.print("Enter Bike ID to Rent: "); int bikeId = sc.nextInt();

        List<String> bikes = Bike.readBikes(); 
        boolean rented=false;

        for(int i=0;i<bikes.size();i++){
            String line = bikes.get(i);
            if(line.isEmpty()) continue; // skip empty lines
            String[] parts = line.split(",");
            if(Integer.parseInt(parts[0].trim())==bikeId && parts[2].trim().equals("true")){
                bikes.set(i, parts[0]+","+parts[1]+",false"); 
                rented=true;
            }
        }

        if(rented){
            BufferedWriter bw = new BufferedWriter(new FileWriter("bikes.txt"));
            for(String b : bikes){ bw.write(b); bw.newLine(); }
            bw.close();

            BufferedWriter bw2 = new BufferedWriter(new FileWriter("rentals.txt", true));
            bw2.write(userId + "," + bikeId); bw2.newLine(); bw2.close();

            System.out.println("Bike rented successfully.");
        } else System.out.println("Bike not available.");
    }

    static void returnBike() throws Exception {
        System.out.print("Enter Bike ID to Return: "); int bikeId = sc.nextInt();

        List<String> bikes = Bike.readBikes();
        for(int i=0;i<bikes.size();i++){
            String line = bikes.get(i);
            if(line.isEmpty()) continue;
            String[] parts = line.split(",");
            if(Integer.parseInt(parts[0].trim())==bikeId) bikes.set(i, parts[0]+","+parts[1]+",true");
        }

        BufferedWriter bw = new BufferedWriter(new FileWriter("bikes.txt"));
        for(String b : bikes){ bw.write(b); bw.newLine(); } bw.close();

        List<String> rentals = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader("rentals.txt"));
        String line;
        while((line = br.readLine())!=null){
            if(line.trim().isEmpty()) continue;
            if(!line.split(",")[1].trim().equals(""+bikeId)) rentals.add(line.trim());
        }
        br.close();

        bw = new BufferedWriter(new FileWriter("rentals.txt"));
        for(String r : rentals){ bw.write(r); bw.newLine(); } bw.close();

        System.out.println("Bike returned successfully.");
    }
}
