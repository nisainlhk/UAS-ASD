import java.util.Scanner;

class Menu {
    String nama;
    int harga;

    Menu(String nama, int harga) {
        this.nama = nama;
        this.harga = harga;
    }
}

public class Restoran {
    static Scanner in = new Scanner(System.in);

    static Menu[] daftarMenu = new Menu[100];
    static int jumlahMenu = 0;

    public static void main(String[] args) {
        int pilihan;

        do {
            System.out.println("=== SISTEM KASIR RESTORAN ===");
            System.out.println("1. Tambah Menu");
            System.out.println("2. Tampilkan Semua Menu");
            System.out.println("3. Urutkan Menu Berdasarkan Harga (Ascending)");
            System.out.println("4. Cari Menu (Binary Search)");
            System.out.println("5. Hitung Total Harga & Cetak Struk (Rekursif)");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            pilihan = in.nextInt();

            System.out.println();

            switch (pilihan) {
                case 1:
                    tambahMenu();
                    break;

                case 2:
                    tampilkanMenu();
                    break;

                case 3:
                    sortHargaAscending();
                    System.out.println(">> Menu berhasil diurutkan dari harga termurah!\n");
                    tampilkanMenu();
                    break;

                case 4:
                    cariMenu();
                    break;

                case 5:
                    cetakStruk();
                    break;

                case 0:
                    System.out.println("Terima kasih!");
                    break;

                default:
                    System.out.println("Pilihan tidak valid.\n");
            }

        } while (pilihan != 0);
    }

    // ========================= TAMBAH MENU =========================
    static void tambahMenu() {
        in.nextLine(); 

        System.out.print("Masukkan Nama Menu : ");
        String nama = in.nextLine();

        System.out.print("Masukkan Harga     : ");
        int harga = in.nextInt();

        daftarMenu[jumlahMenu] = new Menu(nama, harga);
        jumlahMenu++;

        System.out.println(">> Menu berhasil ditambahkan!\n");
    }

    // ========================= TAMPILKAN MENU =========================
    static void tampilkanMenu() {
        if (jumlahMenu == 0) {
            System.out.println(">> Belum ada menu.\n");
            return;
        }

        System.out.println("==== DAFTAR MENU ====");
        for (int i = 0; i < jumlahMenu; i++) {
            System.out.println((i + 1) + ". " + daftarMenu[i].nama +
                    " | Harga: " + daftarMenu[i].harga);
        }
        System.out.println();
    }

    // ========================= SORT HARGA ASCENDING =========================
    static void sortHargaAscending() {
        for (int i = 0; i < jumlahMenu - 1; i++) {
            for (int j = 0; j < jumlahMenu - i - 1; j++) {
                if (daftarMenu[j].harga > daftarMenu[j + 1].harga) {
                    Menu temp = daftarMenu[j];
                    daftarMenu[j] = daftarMenu[j + 1];
                    daftarMenu[j + 1] = temp;
                }
            }
        }
    }

    // ========================= CARI MENU (BINARY SEARCH) =========================
    static void cariMenu() {
        if (jumlahMenu == 0) {
            System.out.println(">> Belum ada menu.\n");
            return;
        }

        in.nextLine(); 
        System.out.print("Masukkan nama menu yang dicari: ");
        String key = in.nextLine();

        sortNama(); // urutkan dulu supaya binary search valid

        int index = binarySearch(key);

        if (index != -1) {
            System.out.println(">> Menu ditemukan:");
            System.out.println("Nama  : " + daftarMenu[index].nama);
            System.out.println("Harga : " + daftarMenu[index].harga + "\n");
        } else {
            System.out.println(">> Menu tidak ditemukan.\n");
        }
    }

    // SORT UNTUK SEARCHING (sort by Nama)
    static void sortNama() {
        for (int i = 0; i < jumlahMenu - 1; i++) {
            for (int j = 0; j < jumlahMenu - i - 1; j++) {
                if (daftarMenu[j].nama.compareToIgnoreCase(daftarMenu[j + 1].nama) > 0) {
                    Menu temp = daftarMenu[j];
                    daftarMenu[j] = daftarMenu[j + 1];
                    daftarMenu[j + 1] = temp;
                }
            }
        }
    }

    static int binarySearch(String key) {
        int left = 0, right = jumlahMenu - 1;

        while (left <= right) {
            int mid = (left + right) / 2;

            int cmp = key.compareToIgnoreCase(daftarMenu[mid].nama);

            if (cmp == 0)
                return mid;
            else if (cmp > 0)
                left = mid + 1;
            else
                right = mid - 1;
        }
        return -1;
    }

    // ========================= FUNGSI REKURSIF TOTAL HARGA =========================
    static int totalHarga(int index) {
        if (index == jumlahMenu)
            return 0;
        return daftarMenu[index].harga + totalHarga(index + 1);
    }

    // ========================= CETAK STRUK =========================
    static void cetakStruk() {
        if (jumlahMenu == 0) {
            System.out.println(">> Tidak ada menu untuk dicetak.\n");
            return;
        }

        int total = totalHarga(0);

        System.out.println("=====================================");
        System.out.println("             STRUK PEMBAYARAN        ");
        System.out.println("=====================================");

        for (int i = 0; i < jumlahMenu; i++) {
            System.out.printf("%-20s Rp %,d\n",
                    daftarMenu[i].nama, daftarMenu[i].harga);
        }

        System.out.println("-------------------------------------");
        System.out.printf("TOTAL                Rp %,d\n", total);
        System.out.println("=====================================\n");
    }
}
