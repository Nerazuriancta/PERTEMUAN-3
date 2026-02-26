import java.util.Scanner;

public class DosenDemo21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan Jumlah Data Dosen: ");
        int jumlah = Integer.parseInt(sc.nextLine());

        Dosen21[] arrayOfDosen21 = new Dosen21[jumlah];
        String kode, nama, dummy;
        boolean jenisKelamin;
        int usia;

        for(int i=0; i<jumlah; i++) {
            System.out.println("Masukkan Data Dosen ke-"+(i+1));
            System.out.print("Kode                                      : ");
            kode = sc.nextLine();
            System.out.print("Nama                                      : ");
            nama = sc.nextLine();
            System.out.print("Jenis Kelamin (true = Pria, false=Wanita) : ");
            dummy = sc.nextLine();
            jenisKelamin = Boolean.parseBoolean(dummy);
            System.out.print("Usia                                      : ");
            dummy = sc.nextLine();
            usia = Integer.parseInt(dummy);
            System.out.println("--------------------------------------------------------");

            arrayOfDosen21[i] = new Dosen21(kode, nama, jenisKelamin, usia);
        }

        System.out.println();
        System.out.println("=====Daftar Dosen=====");
        for(int i=0; i<jumlah; i++) {
            System.out.println("Data Dosen ke-"+(i+1));
            arrayOfDosen21[i].cetakInfo();
            System.out.println("---------------------------------------------------------");
        }
    }
}
