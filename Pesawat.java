/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pratikum30042026;

/**
 *
 * @author ACER
 */
public class Pesawat extends Udara {
    private int Muatan;
    
    
   public int getMuatan() {
        return Muatan;
    }
    
    public void setMuatan(int Muatan) {
    this.Muatan = Muatan;
    }
    
    public Pesawat(){
        super();   
    }
            public Pesawat(String nama, int tahunProduksi, boolean mesin, int muatan){
        super(nama,tahunProduksi,mesin);
        this.Muatan = Muatan;}
                
            
 
    public void reset(String nama, int tahunProduksi, boolean mesin, int muatan){
        setNama(nama);
        settahunProduksi(tahunProduksi);
        setMesin(mesin);
        setMuatan(muatan);
    } 
    
    public String kategori(int muatan){
       if(muatan <= 50)
           return "Kecil";
       else if (muatan<=150)
           return "Sedang";
       else 
           return "Besar";
    }
    
    @Override
    public void cetak(){
        super.cetak();
        System.out.println("muatan" +Muatan+"penumpang");
        System.out.println("kategori"+kategori (Muatan));
    
    
        
    }
}
