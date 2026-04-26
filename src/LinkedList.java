class LinkedList {
    Node head;
    int size;

    public LinkedList() {
        head = null;
        size = 0;
    }

    // Tambah buku di akhir daftar (Push)
    public void tambahBuku(String kodeBuku, String judul, String penulis) {
        // Validasi: kodeBuku maksimal 5 karakter
        if (kodeBuku.length() > 5) {
            System.out.println("[ERROR] Kode buku maksimal 5 karakter!");
            return;
        }
        Node baru = new Node(kodeBuku, judul, penulis);
        if (head == null) {
            head = baru;
        } else {
            Node temp = head;
            while (temp.next != null) temp = temp.next;
            temp.next = baru;
        }
        size++;
        System.out.println("Data berhasil ditambahkan!");
    }

    // Hapus buku terakhir dari daftar (Pop)
    public void hapusBuku() {
        if (head == null) {
            System.out.println("Tidak ada data untuk dihapus.");
            return;
        }
        if (head.next == null) {
            System.out.println("Buku '" + head.judul + "' berhasil dihapus.");
            head = null;
        } else {
            Node temp = head;
            while (temp.next.next != null) temp = temp.next;
            System.out.println("Buku '" + temp.next.judul + "' berhasil dihapus.");
            temp.next = null;
        }
        size--;
    }

    // Cari buku berdasarkan kodeBuku
    public void cariBuku(String kodeBuku) {
        Node temp = head;
        while (temp != null) {
            if (temp.kodeBuku.equalsIgnoreCase(kodeBuku)) {
                System.out.println("Buku ditemukan!");
                System.out.printf("Kode: %-6s | Judul: %-25s | Penulis: %s%n",
                        temp.kodeBuku, temp.judul, temp.penulis);
                return;
            }
            temp = temp.next;
        }
        System.out.println("Buku tidak ditemukan.");
    }

    // Tampilkan semua buku
    public void tampilkanSemua() {
        if (head == null) {
            System.out.println("Daftar buku kosong.");
            return;
        }
        System.out.println("\nDaftar Buku:");
        System.out.println("-".repeat(65));
        Node temp = head;
        int no = 1;
        while (temp != null) {
            System.out.printf("%d. Kode: %-6s | Judul: %-25s | Penulis: %s%n",
                    no++, temp.kodeBuku, temp.judul, temp.penulis);
            temp = temp.next;
        }
        System.out.println("-".repeat(65));
        System.out.println("Total Buku: " + size);
    }
}
