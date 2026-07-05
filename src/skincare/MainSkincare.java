package skincare;

import java.util.Scanner;
import java.util.InputMismatchException;

public class MainSkincare {
    public static void main(String[] args) {
        
        ProdukSkincare[] katalog = {
            new Serum("Serum Niacinamide", 75000, 10, "Mencerahkan"),
            new Serum("Serum Salicylic", 80000, 5, "Anti Jerawat"),
            new ProdukSkincare("Sunscreen SPF 50", 50000, 15)
        };

        Scanner input = new Scanner(System.in); 

        while (true) {
            System.out.print("\nMenu: [1] Katalog  [2] Beli  [3] Keluar | Pilih: ");
            
            try {
                int pilih = input.nextInt();

                if (pilih == 1) {
                    System.out.println("\n--- Daftar Skincare ---");
                    for (ProdukSkincare p : katalog) {
                        p.tampilkaninfo(); 
                        System.out.println("-----------------");
                    }
                } 
                else if (pilih == 2) {
                    System.out.print("No Produk (1-3): ");
                    int no = input.nextInt() - 1; 
                    System.out.print("Jumlah Beli: ");
                    int jml = input.nextInt();

                    if (no >= 0 && no < 3 && katalog[no].getStok() >= jml) {
                        katalog[no].setStok(katalog[no].getStok() - jml);
                        System.out.println(">> Sukses beli " + jml + " " + katalog[no].getNamaProduk());
                    } else {
                        System.out.println(">> GAGAL: Stok kurang atau No Produk salah!");
                    }
                } 
                else if (pilih == 3) {
                    System.out.println("Terima kasih sudah berbelanja!");
                    break; 
                } 
                else {
                    System.out.println(">> Pilihan tidak ada di menu.");
                }

            } catch (InputMismatchException e) {
                System.out.println(">> ERROR: Masukkan angka, jangan huruf!");
                input.nextLine(); 
            }
        }
        input.close();
    }
}