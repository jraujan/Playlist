import java.util.Scanner;

class Node {
    String lagu;
    Node next;

    Node(String lagu) {
        this.lagu = lagu;
        this.next = null;
    }
}

class Playlist {

    Node head;

    // TAMBAH LAGU
    void tambahLagu(String lagu) {
        Node baru = new Node(lagu);

        if (head == null) {
            head = baru;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = baru;
        }
        System.out.println("Lagu berhasil ditambahkan.");
    }

    // TAMPILKAN LAGU
    void tampilkanLagu() {
        if (head == null) {
            System.out.println("Playlist kosong.");
            return;
        }

        Node temp = head;
        int nomor = 1;

        System.out.println("\n=== DAFTAR LAGU ===");

        while (temp != null) {
            System.out.println(nomor + ". " + temp.lagu);
            temp = temp.next;
            nomor++;
        }
    }

    // HAPUS LAGU
    void hapusLagu(String lagu) {
        if (head == null) {
            System.out.println("Playlist kosong.");
            return;
        }

        if (head.lagu.equalsIgnoreCase(lagu)) {
            head = head.next;
            System.out.println("Lagu berhasil dihapus.");
            return;
        }

        Node temp = head;
        while (temp.next != null && !temp.next.lagu.equalsIgnoreCase(lagu)) {
            temp = temp.next;
        }

        if (temp.next == null) {
            System.out.println("Lagu tidak ditemukan.");
        } else {
            temp.next = temp.next.next;
            System.out.println("Lagu berhasil dihapus.");
        }
    }

    // CARI LAGU
    void cariLagu(String lagu) {
        if (head == null) {
            System.out.println("Playlist kosong.");
            return;
        }

        Node temp = head;
        int posisi = 1;
        boolean ditemukan = false;

        while (temp != null) {
            if (temp.lagu.equalsIgnoreCase(lagu)) {
                System.out.println("Lagu ditemukan di posisi ke-" + posisi);
                ditemukan = true;
                break;
            }
            temp = temp.next;
            posisi++;
        }

        if (!ditemukan) {
            System.out.println("Lagu tidak ditemukan.");
        }
    }
}

public class PlaylistLinkedList {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Playlist playlist = new Playlist();
        int pilih;

        do {
            System.out.println("\n=== PLAYLIST MUSIK ===");
            System.out.println("1. Tambah Lagu");
            System.out.println("2. Tampilkan Lagu");
            System.out.println("3. Hapus Lagu");
            System.out.println("4. Cari Lagu");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");

            pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {
                case 1:
                    System.out.print("Masukkan judul lagu: ");
                    String lagu = input.nextLine();
                    playlist.tambahLagu(lagu);
                    break;

                case 2:
                    playlist.tampilkanLagu();
                    break;

                case 3:
                    System.out.print("Masukkan judul lagu yang ingin dihapus: ");
                    String hapus = input.nextLine();
                    playlist.hapusLagu(hapus);
                    break;

                case 4:
                    System.out.print("Masukkan judul lagu yang dicari: ");
                    String cari = input.nextLine();
                    playlist.cariLagu(cari);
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