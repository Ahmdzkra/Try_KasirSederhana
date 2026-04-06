
package tugas.kasir.pkg2;

import java.util.Scanner;

public class TugasKasir2 {
    public static void main(String[] args) {
     Scanner input = new Scanner (System.in);
     System.out.println("                  Aneka Juice                ");
     System.out.println("---------------------------------------------");
     System.out.println("                  Menu Minuman               ");
     System.out.println();
     System.out.println("     1. Jus Apel               Rp 5.000      ");
     System.out.println("     2. Jus Alpukat            Rp 6.000      ");
     System.out.println("     3. Jus Jeruk              Rp 4.000      ");
     System.out.println("     4. Jus Durian             Rp 7.000      ");
     System.out.println("     5. Jus Mangga             Rp 5.000      ");
     System.out.println("---------------------------------------------"); 
     System.out.print("Pilih Minuman =");
     int minuman = input.nextInt();

     System.out.print("Berapa Porsi =");
     int jum_jus = input.nextInt();

     System.out.print("Harga =");
     int harga=input.nextInt();
     
     int total_jus=0;
     String nama_minuman = null;

        switch (minuman) {
            case 1:
                total_jus = jum_jus * 5000;
                nama_minuman = "Jus Apel";
                System.out.println("Jus Apel " + jum_jus + " Porsi = Rp" + total_jus);
                break;
            case 2:
                total_jus = jum_jus * 6000;
                nama_minuman = "Jus Alpukat";
                System.out.println("Jus Alpukat " + jum_jus + " Porsi = Rp" + total_jus);
                break;
            case 3:
                total_jus = jum_jus * 4000;
                nama_minuman = "Jus Jeruk";
                System.out.println("Jus Jeruk " + jum_jus + " Porsi = Rp" + total_jus);
                break;
            case 4:
                total_jus = jum_jus * 7000;
                nama_minuman = "Jus Durian";
                System.out.println("Jus Durian " + jum_jus + " Porsi = Rp" + total_jus);
                break;
            case 5:
                total_jus = jum_jus * 5000;
                nama_minuman = "Jus Mangga";
                System.out.println("Jus Mangga " + jum_jus + " Porsi = Rp" + total_jus);
                break;
            
            default:
                System.out.println("Pilihan tidak tersedia");
        }

     int jum_semua;
     jum_semua = total_jus;
     
     System.out.println();
     System.out.println();
     System.out.println();
     System.out.println("=============================================");
     System.out.println("                  Aneka Juice                ");
     System.out.println("---------------------------------------------");
     System.out.println("                  Kasir : ARI                ");
     System.out.println("---------------------------------------------");
     System.out.println( nama_minuman );
     System.out.println( jum_jus +" x   "+ "Rp" + harga);
     System.out.println("---------------------------------------------");
     System.out.println("Total   = Rp" + jum_semua   );
     System.out.print  ("Tunai   = Rp"               );
     int tunai=input.nextInt();
     int kembalian=tunai - total_jus;
     System.out.println("Kembali = Rp" + kembalian);
     
    }
    
}
