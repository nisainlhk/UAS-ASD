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
            System.out.println("=== PROGRAM INVENTARIS MENU ===");
            System.out.println("1. Tambah Menu");
            System.out.println("2. Tampilkan Semua Menu");
            System.out.println("3. Urutkan Menu Berdasarkan Harga (Ascending)");
            System.out.println("4. Urutkan Menu Berdasarkan Nama (Ascending)");
            System.out.println("5. Cari Menu (Binary Search)");
            System.out.println("6. Hitung Total Harga Menu (Rekursif)");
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
                    sortHarga();
                    System.out.println(">> Menu berhasil diurutkan berdasarkan harga!\n");
                    break;
                case 4:
                    sortNama();
                    System.out.println(">> Menu berhasil diurutkan berdasarkan nama!\n");
                    break;
                case 5:
                    cariMenu();
                    break;
                case 6:
                    int total = totalHarga(0);
                    System.out.println("Total harga semua menu: " + total + "\n");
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
        in.nextLine(); // bersihkan newline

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

    // ========================= SORT HARGA =========================
    static void sortHarga() {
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

    // ========================= SORT NAMA =========================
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

    // ========================= BINARY SEARCH =========================
    static void cariMenu() {
        if (jumlahMenu == 0) {
            System.out.println(">> Belum ada menu.\n");
            return;
        }

        in.nextLine(); // buang newline
        System.out.print("Masukkan nama menu yang dicari: ");
        String key = in.nextLine();

        sortNama(); // urutkan dulu

        int index = binarySearch(key);

        if (index != -1) {
            System.out.println(">> Menu ditemukan:");
            System.out.println("Nama  : " + daftarMenu[index].nama);
            System.out.println("Harga : " + daftarMenu[index].harga + "\n");
        } else {
            System.out.println(">> Menu tidak ditemukan.\n");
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

    // ========================= REKURSIF TOTAL HARGA =========================
    static int totalHarga(int index) {
        if (index == jumlahMenu)
            return 0;
        return daftarMenu[index].harga + totalHarga(index + 1);
    }
}
