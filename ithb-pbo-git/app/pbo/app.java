package pbo;
import java.util.ArrayList;
import java.util.Scanner;

import enums.BahanBakar;
import enums.JenisKapal;
import enums.ModelMobil;
import enums.ModelMotor;
import enums.Penggunaan;

import pbo.model.*;

public class App {
    
    static ArrayList<helikopter> listHelikopter = new ArrayList<>();
    static ArrayList<kapal> listKapal = new ArrayList<>();
    static ArrayList<mobil> listMobil = new ArrayList<>();
    static ArrayList<motor> listMotor = new ArrayList<>();

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int pilihan;

        do {
            System.out.println("1. Menambah Helikopter");
            System.out.println("2. Menambah Kapal");
            System.out.println("3. Menambah Mobil");
            System.out.println("4. Menambah Motor");
            System.out.println("0. Keluar");

            if (!scanner.hasNextInt()) {
                System.out.println("Input tidak valid.");
                scanner.next();
                continue;
            }
            pilihan = scanner.nextInt();

            switch (pilihan) {
                case 1: helikopter(); break;
                case 2: kapal(); break;
                case 3: mobil(); break;
                case 4: motor(); break;
                case 0: System.out.println("Keluar."); break;
                default: System.out.println("Tidak valid.");
            }
        } while (pilihan != 0);
    }

    static void helikopter(){
         System.out.print("Kapasitas: ");
         int kapasitas = scanner.nextInt();
         System.out.print("Penggunaan: ");
         String p = scanner.nextLine;
         Penggunaan penggunaan = P;
         System.out.println("kapasitas="+kapasitas+", penggunaan="+penggunaan);
    }
     static void kapal(){
    }
     static void mobil(){
    }
     static void motor(){
    }




}
