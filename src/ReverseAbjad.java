/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author LENOVO LOQ
 */
public class ReverseAbjad {
    public static void main(String[] args) {
        System.out.println("Huruf Z - A:");

        char huruf = 'Z';

        do{
            System.out.print(huruf + " ");
            huruf--;
        }while(huruf >= 'A');
    }
}
