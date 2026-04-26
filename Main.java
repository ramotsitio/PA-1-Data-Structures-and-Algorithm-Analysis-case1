import java.util.Scanner;

class Node {
    String kodeBuku;
    String judul;
    String penulis;
    Node next;

    Node(String kodeBuku, String judul, String penulis) {
        this.kodeBuku = kodeBuku;
        this.judul = judul;
        this.penulis = penulis;
        this.next = null;
    }
}

class LinkedListBuku {
    Node head;

    // Tambah buku di akhir
    void tambahBuku(String kode, String judul, String penulis) {
        if (kode.length() > 5) {
            System.out.println("Kode buku maksimal 5 karakter!");
            return;
        }

        Node baru = new Node(kode, judul, penulis);

        if (head == null) {
            head = baru;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = baru;
        }

        System.out.println("Data berhasil ditambahkan!");
    }

    // Hapus buku terakhir
    void hapusBuku() {
        if (head == null) {
            System.out.println("Tidak ada data untuk dihapus.");
            return;
        }

        if (head.next == null) {
            head = null;
        } else {
            Node temp = head;
            while (temp.next.next != null) {
                temp = temp.next;
            }
            temp.next = null;
        }

        System.out.println("Data terakhir berhasil dihapus!");
    }

    // Cari buku
    void cariBuku(String kode) {
        Node temp = head;
        while (temp != null) {
            if (temp.kodeBuku.equals(kode)) {
                System.out.println("Buku ditemukan:");
                System.out.println("Kode: " + temp.kodeBuku);
                System.out.println("Judul: " + temp.judul);
                System.out.println("Penulis: " + temp.penulis);
                return;
            }
            temp = temp.next;
        }
        System.out.println("Buku tidak ditemukan.");
    }

    // Tampilkan semua buku
    void tampilkan() {
        Node temp = head;
        int count = 0;

        System.out.println("Daftar Buku:");
        while (temp != null) {
            System.out.println("Kode: " + temp.kodeBuku +
                    " | Judul: " + temp.judul +
                    " | Penulis: " + temp.penulis);
            temp = temp.next;
            count++;
        }

        System.out.println("Total Buku: " + count);
    }
}


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedListBuku list = new LinkedListBuku();
        int pilih;

        do {
            System.out.println("\n===== SISTEM DATA BUKU =====");
            System.out.println("1. Tambah Buku");
            System.out.println("2. Hapus Buku");
            System.out.println("3. Cari Buku");
            System.out.println("4. Lihat Semua Buku");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            pilih = sc.nextInt();
            sc.nextLine();

            switch (pilih) {
                case 1:
                    System.out.print("Kode Buku: ");
                    String kode = sc.nextLine();
                    System.out.print("Judul: ");
                    String judul = sc.nextLine();
                    System.out.print("Penulis: ");
                    String penulis = sc.nextLine();
                    list.tambahBuku(kode, judul, penulis);
                    break;

                case 2:
                    list.hapusBuku();
                    break;

                case 3:
                    System.out.print("Masukkan kode: ");
                    String cari = sc.nextLine();
                    list.cariBuku(cari);
                    break;

                case 4:
                    list.tampilkan();
                    break;

            }
        } while (pilih != 5);

        System.out.println("Program selesai.");
    }
}