/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author LENOVO LOQ
 */
public class BilanganGanjilGenap {
    public static void main(String[] args) {
        int n = 20, a = 0, hasilGenap = 0, hasilGanjil = 0;
        System.out.println("Bilangan Genap:");

        while(a <= n){
            if(a % 2 == 0){
                System.out.print(a + " ");
                hasilGenap += a;
            }
            a++;
        }
        System.out.println("\nJumlah : " + hasilGenap);

        System.out.println("\n\nBilangan Ganjil:");
        a = 0;

        while(a <= n){
            if(a % 2 != 0){
                System.out.print(a + " ");
                hasilGanjil += a;
            }
            a++;
        }
        System.out.println("\nJumlah : " + hasilGanjil);
    }
}
