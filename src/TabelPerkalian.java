/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author LENOVO LOQ
 */
import java.util.Scanner;

public class TabelPerkalian {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int ukuran;

        do{
            System.out.print("Masukkan n (<=10): ");
            ukuran = input.nextInt();
        }while(ukuran > 10 || ukuran <= 0);

        System.out.println("\nTabel Perkalian " + ukuran + " x " + ukuran);

        System.out.print("\t");
        for(int i=1; i<=ukuran; i++){
            System.out.print(i + "\t");
        }
        System.out.println();
        for(int i=1; i<=ukuran; i++){
            System.out.print(i + "\t");

            for(int j=1; j<=ukuran; j++){
                System.out.print(i*j + "\t");
            }

            System.out.println();
        }
    }
}
