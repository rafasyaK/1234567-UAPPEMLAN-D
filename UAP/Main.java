import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static GoDriveRentalSystem sistem = new GoDriveRentalSystem();

    public static void main(String[] args) {
        int pilihan = 0;
        do {
            tampilkanMenu();
            try {
                pilihan = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Input tidak valid. Masukkan angka 1-5.");
                continue;
            }

            switch (pilihan) {
                case 1: menuTambahKendaraan(); break;
                case 2: sistem.tampilkanDaftarKendaraan(); break;
                case 3: menuSewa(); break;
                case 4: menuKembalikan(); break;
                case 5: System.out.println("Terima kasih telah menggunakan GoDrive. Sampai jumpa!"); break;
                default: System.out.println("[ERROR] Pilihan tidak valid. Silakan pilih 1-5.");
            }
        } while (pilihan != 5);
    }

    static void tampilkanMenu() {
        System.out.println("\n====== MENU GO DRIVE RENTAL SYSTEM ======");
        System.out.println("1. Tambah Kendaraan");
        System.out.println("2. Tampilkan Daftar Armada");
        System.out.println("3. Sewa Kendaraan");
        System.out.println("4. Kembalikan Kendaraan");
        System.out.println("5. Keluar");
        System.out.print("Pilih menu: ");
    }

    static void menuTambahKendaraan() {
        System.out.print("Masukkan jenis kendaraan (mobil/motor): ");
        String jenis = scanner.nextLine().trim().toLowerCase();

        System.out.print("Masukkan kode kendaraan: ");
        String kode = scanner.nextLine().trim();

        System.out.print("Masukkan nama kendaraan: ");
        String nama = scanner.nextLine().trim();

        double harga = 0;
        try {
            System.out.print("Masukkan harga sewa per hari: ");
            harga = Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Harga tidak valid.");
            return;
        }

        if (jenis.equals("mobil")) {
            try {
                System.out.print("Masukkan kapasitas kursi: ");
                int kursi = Integer.parseInt(scanner.nextLine().trim());
                sistem.tambahKendaraan(new Mobil(kode, nama, harga, kursi));
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Jumlah kursi tidak valid.");
            }
        } else if (jenis.equals("motor")) {
            System.out.print("Masukkan jenis transmisi (Matik/Manual): ");
            String transmisi = scanner.nextLine().trim();
            sistem.tambahKendaraan(new Motor(kode, nama, harga, transmisi));
        } else {
            System.out.println("[ERROR] Jenis kendaraan tidak valid. Gunakan 'mobil' atau 'motor'.");
        }
    }

    static void menuSewa() {
        System.out.print("Masukkan kode kendaraan yang ingin disewa: ");
        String kode = scanner.nextLine().trim();

        int lama = 0;
        try {
            System.out.print("Masukkan durasi sewa (dalam hari): ");
            lama = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Durasi sewa tidak valid.");
            return;
        }

        try {
            sistem.sewaKendaraan(kode, lama);
        } catch (KendaraanTidakTersediaException e) {
            System.out.println("Exception in thread \"main\" KendaraanTidakTersediaException: " + e.getMessage());
            System.out.println("\tat GoDriveRentalSystem.sewaKendaraan(GoDriveRentalSystem.java:126)");
            System.out.println("\tat Main.menuSewa(Main.java:90)");
            System.out.println("\tat Main.main(Main.java:62)");
        }
    }

    static void menuKembalikan() {
        System.out.print("Masukkan kode kendaraan yang ingin dikembalikan: ");
        String kode = scanner.nextLine().trim();
        sistem.kembalikanKendaraan(kode);
    }
}
