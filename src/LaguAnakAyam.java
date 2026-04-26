/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author LENOVO LOQ
 */
import java.util.Scanner;

public class LaguAnakAyam {
    public static void tekKotek() {
        System.out.println("Tek kotek kotek kotek");
        System.out.println("Anak ayam turun berkotek");
    }
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah anak ayam: ");
        int n = input.nextInt();

        for(int i=n; i>=1; i--){
            System.out.println("");
            tekKotek();
            if(i==1){
                System.out.println("Anak ayam turun 1\nMati satu tinggal induknya");
            }
            else{
                System.out.println("Anak ayam turun " + i + "\nMati satu tinggal " + (i-1));
            }
        }
    }
}
