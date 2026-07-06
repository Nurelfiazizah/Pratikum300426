/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pratikum30042026;

/**
 *
 * @author ACER
 */
public class Udara  extends Kendaraan{
    private boolean mesin;
    
    public Udara(){
        super();
    }
    
    public Udara(String nama, int tahunProduksi, boolean mesin){
         super(nama, tahunProduksi);
         this.mesin = mesin;
    }
    
     public Boolean getMesin() {
        return mesin;
    }
     
      public void setMesin(boolean mesin) {
        this.mesin = mesin;
    }
      
    @Override
     public void cetak(){
         super.cetak();
      System.out.println("Menggunakan Mesin: " + (mesin ? "Ya" : "Tidak")); 
    }    
}
