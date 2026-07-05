package skincare;

public class ProdukSkincare {
    private String namaProduk;
    private int harga;
    private int stok;
    
    public ProdukSkincare(String namaProduk, int harga, int stok) {
        this.namaProduk = namaProduk;
        this.harga = harga;
        this.stok = stok;
    }
     
    public String getNamaProduk() {
        return namaProduk;
    }

    public int getHarga() {
        return harga;
    }

    public int getStok() {
        return stok;
    }
    
    public void setStok(int stok) {
        this.stok = stok;
    }
    
    public void tampilkaninfo() {
        System.out.println("NamaProduk : " + namaProduk);
        System.out.println("Harga : " + harga);
        System.out.println("Stok : " + stok);
    }
}
