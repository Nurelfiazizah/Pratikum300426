/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Pratikum30042026;

/**
 *
 * @author ACER
 */
public class MainHewan {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Hewan hewanUmum = new Hewan ("Makhluk");
        Kucing kucingku = new Kucing ("miuuu");
        Anjing anjingku= new Anjing ("joyy");
        
        
        hewanUmum.tampilkanNama();
        hewanUmum.bersuara();
        
        System.out.println();
        
        kucingku.tampilkanNama();
        kucingku.bersuara();
        
        System.out.println();
        
        
        anjingku.tampilkanNama();
        anjingku.bersuara();
        
        
       System.out.println();
    }
    
}
