/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pratikum30042026;

/**
 *
 * @author ACER
 */
public class Anjing extends Hewan {
    public Anjing(String nama){
        super(nama);
    
    }
    
    @Override
    public void bersuara(){
        super.bersuara();
    System.out.println(nama + "suaranya : Guk Guk Guk Guk");
    }
    
}
