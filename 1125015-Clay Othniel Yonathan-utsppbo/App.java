import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
import model.*;

public class App {
    Scanner s = new Scanner(System.in);
    ArrayList<Gadget> daftarGadget = new ArrayList<>();
    int choice = -1;
    while (choice != 0) {
            System.out.println("\nMenu Kendaraan :");
            System.out.println("1.Tambah device");
            System.out.println("2.Tampilkan semua device");
            System.out.println("0.Exit");
            choice = s.nextInt();

            switch(choice){
                case 1:
                    tambahDevice();
                    break;
                case 2;
                    prinvDevice();
                    break;
                case 0;
                    System.out.print("exit");
                    break;
            }
    }
}