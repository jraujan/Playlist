import java.util.Scanner;

public class PlaylistArray {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String[] lagu = new String[5];
        int jumlah = 0;
        int pilih;

        do {
            System.out.println("\n=== PLAYLIST MUSIK ===");
            System.out.println("1. Tambah Lagu");
            System.out.println("2. Tampilkan Lagu");
            System.out.println("3. Hapus Lagu");
            System.out.println("4. Cari Lagu");
            System.out.println("5. Keluar");
            System.out.print("Pilih: ");

            pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {
                case 1:
                    if (jumlah < lagu.length) {
                        System.out.print("Judul lagu: ");
                        lagu[jumlah] = input.nextLine();
                        jumlah++;
                        System.out.println("Lagu berhasil ditambahkan.");
                    } else {
                        System.out.println("Playlist penuh!");
                    }
                    break;

                case 2:
                    if (jumlah == 0) {
                        System.out.println("Playlist kosong.");
                    } else {
                        System.out.println("\n=== DAFTAR LAGU ===");
                        for (int i = 0; i < jumlah; i++) {
                            System.out.println((i + 1) + ". " + lagu[i]);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Masukkan judul lagu yang ingin dihapus: ");
                    String hapus = input.nextLine();
                    boolean ditemukanHapus = false;

                    for (int i = 0; i < jumlah; i++) {
                        if (lagu[i].equalsIgnoreCase(hapus)) {
                            // Geser array ke kiri
                            for (int j = i; j < jumlah - 1; j++) {
                                lagu[j] = lagu[j + 1];
                            }
                            jumlah--;
                            ditemukanHapus = true;
                            System.out.println("Lagu berhasil dihapus.");
                            break;
                        }
                    }

                    if (!ditemukanHapus) {
                        System.out.println("Lagu tidak ditemukan.");
                    }
                    break;

                case 4:
                    System.out.print("Masukkan judul lagu yang dicari: ");
                    String cari = input.nextLine();
                    boolean ditemukanCari = false;

                    for (int i = 0; i < jumlah; i++) {
                        if (lagu[i].equalsIgnoreCase(cari)) {
                            System.out.println("Lagu ditemukan di posisi ke-" + (i + 1));
                            ditemukanCari = true;
                            break;
                        }
                    }

                    if (!ditemukanCari) {
                        System.out.println("Lagu tidak ditemukan.");
                    }
                    break;

                case 5:
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Menu tidak tersedia.");
            }

        } while (pilih != 5);

        input.close();
    }
}