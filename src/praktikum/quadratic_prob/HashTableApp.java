package praktikum.quadratic_prob;

// File: HashTableApp.java
public class HashTableApp {
    public static void main(String[] args) {
        int tableSize = 15;
        HashTable ht = new HashTable(tableSize);

        // Kita akan insert 4 data yang semuanya memiliki hash 10 (mod 15)
        // 10 % 15 = 10
        // 25 % 15 = 10
        // 40 % 15 = 10
        // 55 % 15 = 10

        System.out.println("--- Memasukkan 4 item (10, 25, 40, 55) ---");
        ht.insert(10); // Hash: 10. Posisi: 10 (x)
        ht.insert(25); // Hash: 10. Kolisi! Coba x + 1^2 = 10 + 1 = 11. Posisi: 11
        ht.insert(40); // Hash: 10. Kolisi! Coba 11 (isi). Coba x + 2^2 = 10 + 4 = 14. Posisi: 14
        ht.insert(55); // Hash: 10. Kolisi! Coba 11 (isi), 14 (isi). Coba x + 3^2 = 10 + 9 = 19. (19 % 15 = 4). Posisi: 4

        System.out.println("--- Tabel setelah insert ---");
        ht.displayTable();

        // Cari item 40 (yang posisinya "melompat")
        System.out.println("Mencari key 40...");
        Data found = ht.find(40);
        if (found != null) {
            System.out.println("DITEMUKAN key: " + found.getKey());
        } else {
            System.out.println("TIDAK DITEMUKAN");
        }
        System.out.println("");

        // Hapus item 25 (yang ada di tengah rantai probe)
        System.out.println("--- Menghapus key 25 (di indeks 11) ---");
        ht.delete(25);
        System.out.println("--- Tabel setelah delete 25 ---");
        ht.displayTable();

        // Cari lagi item 40. Ini HARUS TETAP DITEMUKAN
        // berkat 'nonItem' (penanda ##)
        System.out.println("Mencari key 40 (setelah 25 dihapus)...");
        Data foundAgain = ht.find(40);
        if (foundAgain != null) {
            System.out.println("DITEMUKAN key: " + foundAgain.getKey());
        } else {
            System.out.println("TIDAK DITEMUKAN");
        }
    }
}
