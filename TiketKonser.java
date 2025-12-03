import java.util.Scanner;

class Ticket {
    String kategori;
    int harga;

    Ticket(String kategori, int harga) {
        this.kategori = kategori;
        this.harga = harga;
    }
}

public class TiketKonser {

    static Scanner in = new Scanner(System.in);

    // daftar tiket
    static Ticket[] daftarTiket = new Ticket[100];
    static int jumlahTiket = 0;

    // keranjang pesanan
    static Ticket[] keranjang = new Ticket[100];
    static int[] qty = new int[100];
    static int jumlahPesanan = 0;

    public static void main(String[] args) {

        // DATA DEFAULT
        tambahTiketOtomatis("VVIP", 2500000);
        tambahTiketOtomatis("VIP", 1800000);
        tambahTiketOtomatis("Platinum", 1500000);
        tambahTiketOtomatis("Gold", 1000000);
        tambahTiketOtomatis("Silver", 750000);
        tambahTiketOtomatis("Festival", 500000);

        int pilihan;

        do {
            System.out.println("===== SISTEM TIKETING KONSER =====");
            System.out.println("1. Pesan Tiket");
            System.out.println("2. Tampilkan Semua Tiket");
            System.out.println("3. Urutkan Harga Tiket (Quick Sort)");
            System.out.println("4. Cari Tiket (Binary Search)");
            System.out.println("5. Cetak Struk (Rekursif)");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = in.nextInt();

            System.out.println();

            switch (pilihan) {
                case 1:
                    pesanTiket();
                    break;

                case 2:
                    tampilkanTiket();
                    break;

                case 3:
                    quickSort(daftarTiket, 0, jumlahTiket - 1);
                    System.out.println(">> Tiket berhasil diurutkan berdasarkan harga (termurah ke termahal)\n");
                    tampilkanTiket();
                    break;

                case 4:
                    cariTiket();
                    break;

                case 5:
                    cetakStruk();
                    break;

                case 0:
                    System.out.println("Terima kasih!");
                    break;

                default:
                    System.out.println("Pilihan tidak valid.\n");
                    break;
            }

        } while (pilihan != 0);
    }

    // ===================== TAMBAH TIKET =====================
    static void tambahTiketOtomatis(String kategori, int harga) {
        daftarTiket[jumlahTiket] = new Ticket(kategori, harga);
        jumlahTiket++;
    }

    // ===================== TAMPILKAN TIKET =====================
    static void tampilkanTiket() {
        System.out.println("===== DAFTAR TIKET KONSER =====");
        for (int i = 0; i < jumlahTiket; i++) {
            System.out.println((i + 1) + ". " + daftarTiket[i].kategori +
                    " | Harga: Rp " + daftarTiket[i].harga);
        }
        System.out.println();
    }

    // ===================== PESAN TIKET =====================
    static void pesanTiket() {
        tampilkanTiket();

        System.out.print("Masukkan nomor tiket yang ingin dipesan: ");
        int pilihan = in.nextInt();

        if (pilihan < 1 || pilihan > jumlahTiket) {
            System.out.println(">> Nomor tiket tidak valid!\n");
            return;
        }

        System.out.print("Masukkan jumlah pembelian: ");
        int jumlah = in.nextInt();

        keranjang[jumlahPesanan] = daftarTiket[pilihan - 1];
        qty[jumlahPesanan] = jumlah;
        jumlahPesanan++;

        System.out.println(">> Tiket berhasil ditambahkan ke keranjang!\n");
    }

    // ===================== QUICK SORT (HARGA) =====================
    static void quickSort(Ticket[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);

            quickSort(arr, low, pi - 1);  // kiri
            quickSort(arr, pi + 1, high); // kanan
        }
    }

    static int partition(Ticket[] arr, int low, int high) {
        int pivot = arr[high].harga;
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j].harga < pivot) {
                i++;

                Ticket temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        Ticket temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }
                                                                                                                                                                                                                                      
    // ===================== SEARCHING (BINARY SEARCH) =====================
    static void cariTiket() {
        in.nextLine();
        System.out.print("Masukkan kategori tiket yang dicari: ");
        String key = in.nextLine();

        // urutkan dulu berdasarkan nama (agar cocok untuk binary search)
        sortNama();

        int index = binarySearch(key);

        if (index != -1) {
            System.out.println(">> Tiket ditemukan:");
            System.out.println("Kategori : " + daftarTiket[index].kategori);
            System.out.println("Harga    : Rp " + daftarTiket[index].harga + "\n");
        } else {
            System.out.println(">> Tiket tidak ditemukan.\n");
        }
    }

    static void sortNama() {
        for (int i = 0; i < jumlahTiket - 1; i++) {
            for (int j = 0; j < jumlahTiket - i - 1; j++) {
                if (daftarTiket[j].kategori.compareToIgnoreCase(daftarTiket[j + 1].kategori) > 0) {
                    Ticket temp = daftarTiket[j];
                    daftarTiket[j] = daftarTiket[j + 1];
                    daftarTiket[j + 1] = temp;
                }
            }
        }
    }

    static int binarySearch(String key) {
        int left = 0, right = jumlahTiket - 1;

        while (left <= right) {
            int mid = (left + right) / 2;
            int cmp = key.compareToIgnoreCase(daftarTiket[mid].kategori);

            if (cmp == 0)
                return mid;
            else if (cmp > 0)
                left = mid + 1;
            else
                right = mid - 1;
        }

        return -1;
    }

    // ===================== REKURSIF HITUNG TOTAL =====================
    static int totalHarga(int index) {
        if (index == jumlahPesanan)
            return 0;

        int subtotal = keranjang[index].harga * qty[index];

        return subtotal + totalHarga(index + 1);
    }

    // ===================== CETAK STRUK =====================
    static void cetakStruk() {
        if (jumlahPesanan == 0) {
            System.out.println(">> Keranjang masih kosong.\n");
            return;
        }

        int total = totalHarga(0);

        System.out.println("===================================");
        System.out.println("             STRUK PEMBELIAN       ");
        System.out.println("===================================");

        for (int i = 0; i < jumlahPesanan; i++) {
            System.out.printf("%-15s x%-2d  Rp %,d\n",
                    keranjang[i].kategori,
                    qty[i],
                    keranjang[i].harga * qty[i]);
        }

        System.out.println("-----------------------------------");
        System.out.printf("TOTAL               Rp %,d\n", total);
        System.out.println("===================================\n");
    }
}