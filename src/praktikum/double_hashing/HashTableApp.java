package praktikum.double_hashing;

// File: HashTableApp.java
public class HashTableApp {
    public static void main(String[] args) {
        int tableSize = 13; // Ukuran tabel (Prima)
        int primeC = 5;     // Konstanta 'c' (Prima < size)

        HashTable ht = new HashTable(tableSize, primeC);

        // --- Demo Insert ---
        // Kita akan insert 5 data yang semua h1-nya sama (key % 13 = 10)
        // 10 % 13 = 10
        // 23 % 13 = 10
        // 36 % 13 = 10
        // 49 % 13 = 10
        // 62 % 13 = 10

        System.out.println("--- Memasukkan 5 item (10, 23, 36, 49, 62) ---");
        // Key: 10 -> h1=10, h2=5-(10%5)=5. Posisi: 10
        ht.insert(new Data(10));
        // Key: 23 -> h1=10 (Kolisi!), h2=5-(23%5)=2. Posisi: (10+2)%13 = 12
        ht.insert(new Data(23));
        // Key: 36 -> h1=10 (Kolisi!), h2=5-(36%5)=4. Posisi: (10+4)%13 = 1
        ht.insert(new Data(36));
        // Key: 49 -> h1=10 (Kolisi!), h2=5-(49%5)=1. Posisi: (10+1)%13 = 11
        ht.insert(new Data(49));
        // Key: 62 -> h1=10 (Kolisi!), h2=5-(62%5)=3. Posisi: (10+3)%13 = 0
        ht.insert(new Data(62));

        System.out.println("--- Tabel setelah insert ---");
        ht.displayTable();

        // --- Demo Find ---
        System.out.println("Mencari key 36 (yang mengalami kolisi)...");
        Data found = ht.find(36);
        System.out.println("Hasil: " + (found != null ? "DITEMUKAN" : "TIDAK DITEMUKAN"));
        System.out.println("");

        // --- Demo Delete ---
        System.out.println("--- Menghapus key 23 (di indeks 12) ---");
        ht.delete(23);
        System.out.println("--- Tabel setelah delete 23 ---");
        ht.displayTable();

        // --- Demo Find (setelah delete) ---
        // Pencarian 36 harus tetap berhasil melewati sel ##
        System.out.println("Mencari key 36 lagi (melewati sel ##)...");
        Data foundAgain = ht.find(36);
        System.out.println("Hasil: " + (foundAgain != null ? "DITEMUKAN" : "TIDAK DITEMUKAN"));
    }
}
