// Kelas Data dan HashTable (diasumsikan ada di file lain atau di atas kelas ini)
// ... (Kode Data.java dan HashTable.java dari respons sebelumnya) ...

// File: HashTableApp.java
public class HashTableApp {
    public static void main(String[] args) {
        int tableSize = 15;
        HashTable ht = new HashTable(tableSize);

        // --- (Kode insert 10 item awal) ---
        int[] dataAwal = {10, 22, 31, 4, 15, 28, 17, 88, 5, 1};
        for (int data : dataAwal) {
            ht.insert(data);
        }

        // --- (Kode insert 5 item baru) ---
        int[] dataBaru = {6, 32, 16, 11, 26};
        for (int data : dataBaru) {
            ht.insert(data);
        }

        System.out.println("--- TABEL SETELAH PENAMBAHAN (15 Item) ---");
        ht.displayTable();

        // -----------------------------------------------
        // BAGIAN BARU: Melakukan Pencarian
        // -----------------------------------------------
        System.out.println("--- PROSES PENCARIAN ---");

        // 1. Mencari data yang ada (tanpa kolisi): 11
        int key1 = 11;
        Data item1 = ht.find(key1);
        if (item1 != null) {
            System.out.println("Mencari key " + key1 + ": DITEMUKAN di indeks 11");
        } else {
            System.out.println("Mencari key " + key1 + ": TIDAK DITEMUKAN");
        }

        // 2. Mencari data yang ada (setelah kolisi): 32
        int key2 = 32;
        Data item2 = ht.find(key2);
        if (item2 != null) {
            System.out.println("Mencari key " + key2 + ": DITEMUKAN di indeks 8");
        } else {
            System.out.println("Mencari key " + key2 + ": TIDAK DITEMUKAN");
        }

        // 3. Mencari data yang TIDAK ADA: 100
        int key3 = 100;
        Data item3 = ht.find(key3);
        if (item3 != null) {
            System.out.println("Mencari key " + key3 + ": DITEMUKAN");
        } else {
            System.out.println("Mencari key " + key3 + ": TIDAK DITEMUKAN");
        }
    }
}