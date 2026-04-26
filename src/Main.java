import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList daftar = new LinkedList();
        int pilihan;

        do {
            System.out.println("\n===== SISTEM DATA BUKU =====");
            System.out.println("1. Tambah Buku");
            System.out.println("2. Hapus Buku");
            System.out.println("3. Cari Buku");
            System.out.println("4. Lihat Semua Buku");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = sc.nextInt();
            sc.nextLine(); // flush newline

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan Kode Buku (maks 5 karakter): ");
                    String kode = sc.nextLine();
                    System.out.print("Masukkan Judul: ");
                    String judul = sc.nextLine();
                    System.out.print("Masukkan Penulis: ");
                    String penulis = sc.nextLine();
                    daftar.tambahBuku(kode, judul, penulis);
                    break;
                case 2:
                    daftar.hapusBuku();
                    break;
                case 3:
                    System.out.print("Masukkan Kode Buku yang dicari: ");
                    String cariKode = sc.nextLine();
                    daftar.cariBuku(cariKode);
                    break;
                case 4:
                    // Validasi: minimal 5 buku untuk tampil peringatan
                    if (daftar.size < 5) {
                        System.out.println("[INFO] Disarankan minimal 5 buku dalam daftar.");
                    }
                    daftar.tampilkanSemua();
                    break;
                case 5:
                    System.out.println("Keluar dari program. Sampai jumpa!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 5);

        sc.close();

    }
}