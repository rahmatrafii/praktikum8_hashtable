package SeparateChaining;

// File: HashChainApp.java

public class HashChainApp {
    public static void main(String[] args) {

        // 1. Buat hash table dengan ukuran 15
        int tableSize = 15;
        HashTable ht = new HashTable(tableSize);

        // Data yang akan dimasukkan (10 item)
        // Saya akan gunakan data yang sama dari contoh linear probing
        // untuk perbandingan: {10, 22, 31, 4, 15, 28, 17, 88, 5, 1}
        int[] dataToInsert = {10, 22, 31, 4, 15, 28, 17, 88, 5, 1};

        // 2. Lakukan penambahan 10 item
        System.out.println("Memasukkan 10 item data...");
        for (int data : dataToInsert) {
            ht.insert(data);
        }

        // 3. Tampilkan isi data
        System.out.println("\n--- Isi Hash Table ---");
        ht.displayTable();
    }
}
