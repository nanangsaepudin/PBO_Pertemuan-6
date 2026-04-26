/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author LENOVO LOQ
 */
public class DeretPrima {
    boolean prima(int n){
        if(n < 2){
            return false;
        }

        for(int i=2; i<n; i++){
            if(n % i == 0){
                return false;
            }
        }
        return true;
    }   
    public static void main(String[] args) {
        DeretPrima bilangan = new DeretPrima();
        int hasilPrima = 0, hasilBukanPrima = 0;

        System.out.println("Bilangan Prima:");
        for(int i=0; i<=20; i++){
            if(bilangan.prima(i)){
                System.out.print(i + " ");
                hasilPrima += i;
            }
        }
        System.out.println("Jumlah : " + hasilPrima);
        System.out.println("\nBilangan Bukan Prima:");
        for(int i=0; i<=20; i++){
            if(!bilangan.prima(i)){
                System.out.print(i + " ");
                hasilBukanPrima += i;
            }
        }
        System.out.println("Jumlah : " + hasilBukanPrima);
    }
}