import java.util.ArrayList;

public class GoDriveRentalSystem {
    private ArrayList<Kendaraan> daftarKendaraan;

    public GoDriveRentalSystem() {
        daftarKendaraan = new ArrayList<>();
    }

    public void tambahKendaraan(Kendaraan k) {
        daftarKendaraan.add(k);
        System.out.println("[INFO] Kendaraan berhasil ditambahkan: "
                + k.getNamaKendaraan() + " (" + k.getKodeKendaraan() + ")");
    }

    public void tampilkanDaftarKendaraan() {
        if (daftarKendaraan.isEmpty()) {
            System.out.println("[INFO] Belum ada kendaraan dalam sistem.");
            return;
        }
        System.out.println("\n=== DAFTAR ARMADA GODRIVE ===");
        int no = 1;
        for (Kendaraan k : daftarKendaraan) {
            System.out.print(no++ + ". ");
            k.tampilInfo();   // polymorphism
        }
        System.out.println();
    }

    public void sewaKendaraan(String kode, int lamaSewa) throws KendaraanTidakTersediaException {
        Kendaraan target = cariKendaraan(kode);

        if (target == null || !target.isTersedia()) {
            throw new KendaraanTidakTersediaException(
                "Kendaraan dengan kode " + kode + " gagal disewa. " +
                "Alasan: Kendaraan sedang disewa atau tidak ditemukan!");
        }

        double biayaDasar = target.hitungBiayaDasar(lamaSewa);  // polymorphism
        target.setTersedia(false);

        System.out.println("\n=== TRANSAKSI SEWA GODRIVE ===");
        System.out.println("Kendaraan Berhasil Disewa!");
        System.out.printf("%-22s: %s (%s)%n", "Unit", target.getNamaKendaraan(), target.getKodeKendaraan());
        System.out.printf("%-22s: %d hari%n", "Lama Sewa", lamaSewa);

        // Rincian biaya
        double biayaPokok = lamaSewa * target.getHargaSewaPerHari();
        System.out.printf("%-22s: Rp %,.0f%n", "Biaya Dasar Harian", biayaPokok);

        if (target instanceof Mobil) {
            Mobil m = (Mobil) target;
            if (m.getJumlahKursi() > 5) {
                System.out.printf("%-22s: Rp %,.0f%n", "Tambahan Kursi (>5)", 50000.0);
            }
        } else if (target instanceof Motor) {
            Motor mt = (Motor) target;
            if (mt.getJenisTransmisi().equalsIgnoreCase("Matik")) {
                double asuransi = 10000 * lamaSewa;
                System.out.printf("%-22s: Rp %,.0f%n", "Asuransi Matik", asuransi);
            }
        }

        System.out.println("------------------------------------------");
        System.out.printf("%-22s: Rp %,.0f%n", "TOTAL BIAYA AKHIR", biayaDasar);
        System.out.println();
    }

    public void kembalikanKendaraan(String kode) {
        Kendaraan target = cariKendaraan(kode);
        if (target == null) {
            System.out.println("[ERROR] Kendaraan dengan kode " + kode + " tidak ditemukan.");
            return;
        }
        if (target.isTersedia()) {
            System.out.println("[INFO] Kendaraan " + target.getNamaKendaraan()
                    + " (" + kode + ") sudah berstatus Tersedia.");
        } else {
            target.setTersedia(true);
            System.out.println("[INFO] Kendaraan " + target.getNamaKendaraan()
                    + " (" + kode + ") berhasil dikembalikan. Status: Tersedia.");
        }
    }

    // helper method
    private Kendaraan cariKendaraan(String kode) {
        for (Kendaraan k : daftarKendaraan) {
            if (k.getKodeKendaraan().equalsIgnoreCase(kode)) return k;
        }
        return null;
    }
}
