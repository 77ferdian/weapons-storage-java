package penyimpanansenjatabp8;
import java.util.Scanner;
//Project Kelompok 8
//Devan
//Ferdia
//Fachriel
public class ProjectKelompok8 {

// Deklarasi array untuk menyimpan nama senjata
    static String[] senjata = new String[10];  // Maksimal 10 senjata
    static int[] jumlahSenjataArray = new int[10];  // Menyimpan jumlah untuk setiap senjata
    static int jumlahSenjata = 0;  // Menghitung jumlah senjata yang dimasukkan   
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int pilihan;

        // Loop untuk menampilkan menu hingga pengguna memilih keluar
        do {
            // Menampilkan menu utama
            System.out.println("\n=== Menu Penyimpanan Senjata ===");
            System.out.println("1. Tambah Senjata");
            System.out.println("2. Tampilkan Daftar Senjata");
            System.out.println("3. Perbarui Senjata");
            System.out.println("4. Hapus Senjata");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = scanner.nextInt();
            scanner.nextLine();  // Membersihkan newline

            // Switch-case untuk mengelola pilihan menu
            switch (pilihan) {
                case 1:
                    tambahSenjata(scanner);
                    break;
                case 2:
                    tampilkanSenjata();
                    break;
                case 3:
                    perbaruiSenjata(scanner);
                    break;
                case 4:
                    hapusSenjata(scanner);
                    break;
                case 5:
                    System.out.println("Keluar dari program...");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }

        } while (pilihan != 5);

        scanner.close();
    }

    // Fungsi untuk menambah senjata ke dalam array
    public static void tambahSenjata(Scanner scanner) {
        if (jumlahSenjata < senjata.length) {
            System.out.print("Masukkan nama senjata baru: ");
            String namaSenjata = scanner.nextLine();
            System.out.print("Masukkan jumlah senjata: ");
            int jumlah = scanner.nextInt();
            scanner.nextLine();  // Membersihkan newline

            senjata[jumlahSenjata] = namaSenjata;
            jumlahSenjataArray[jumlahSenjata] = jumlah;
            jumlahSenjata++;

            System.out.println("Senjata berhasil ditambahkan!");
        } else {
            System.out.println("Penyimpanan penuh! Tidak bisa menambah senjata.");
        }
    }

    // Fungsi untuk menampilkan daftar senjata dan jumlahnya
    public static void tampilkanSenjata() {
        if (jumlahSenjata == 0) {
            System.out.println("Tidak ada senjata yang disimpan.");
        } else {
            System.out.println("\nDaftar Senjata:");
            for (int i = 0; i < jumlahSenjata; i++) {
                System.out.println((i + 1) + ". " + senjata[i] + " - Jumlah: " + jumlahSenjataArray[i]);
            }
        }
    }

    // Fungsi untuk memperbarui senjata dan jumlahnya
    public static void perbaruiSenjata(Scanner scanner) {
        tampilkanSenjata();
        if (jumlahSenjata > 0) {
            System.out.print("Pilih nomor senjata yang ingin diperbarui: ");
            int indeks = scanner.nextInt() - 1;
            scanner.nextLine();  // Membersihkan newline
            if (indeks >= 0 && indeks < jumlahSenjata) {
                System.out.print("Masukkan nama senjata baru: ");
                senjata[indeks] = scanner.nextLine();
                System.out.print("Masukkan jumlah senjata baru: ");
                jumlahSenjataArray[indeks] = scanner.nextInt();
                scanner.nextLine();  // Membersihkan newline
                System.out.println("Senjata berhasil diperbarui!");
            } else {
                System.out.println("Nomor senjata tidak valid.");
            }
        }
    }

    // Fungsi untuk menghapus senjata dan jumlahnya
    public static void hapusSenjata(Scanner scanner) {
        tampilkanSenjata();
        if (jumlahSenjata > 0) {
            System.out.print("Pilih nomor senjata yang ingin dihapus: ");
            int indeks = scanner.nextInt() - 1;
            scanner.nextLine();  // Membersihkan newline
            if (indeks >= 0 && indeks < jumlahSenjata) {
                // Menggeser elemen-elemen array ke kiri setelah penghapusan
                for (int i = indeks; i < jumlahSenjata - 1; i++) {
                    senjata[i] = senjata[i + 1];
                    jumlahSenjataArray[i] = jumlahSenjataArray[i + 1];
                }
                senjata[jumlahSenjata - 1] = null;
                jumlahSenjataArray[jumlahSenjata - 1] = 0;
                jumlahSenjata--;
                System.out.println("Senjata berhasil dihapus!");
            } else {
                System.out.println("Nomor senjata tidak valid.");
            }
        }
    }
} //SELESAI