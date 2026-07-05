package skincare;

public class Serum extends ProdukSkincare {
    private String manfaat;
    
    public Serum(String namaProduk, int harga, int stok, String manfaat) {
        super(namaProduk, harga, stok);
        this.manfaat = manfaat;
    }
    
    @Override
    public void tampilkaninfo() {
        super.tampilkaninfo();
        System.out.println(" Manfaat    : " + manfaat);
    }
}
