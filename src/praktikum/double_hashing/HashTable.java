package praktikum.double_hashing;

// File: HashTable.java
public class HashTable {
    private Data[] hashArray;
    private int size;
    private Data nonItem; // Penanda untuk sel yang sudah dihapus
    private int primeConstant; // Konstanta 'c' untuk hashFunc2

    public HashTable(int size, int c) {
        this.size = size;
        this.primeConstant = c; // 'c' dari soal (misal: 5)
        hashArray = new Data[size];
        nonItem = new Data(-1); // Item "dummy" untuk lazy deletion
    }

    public void displayTable() {
        System.out.println("Table: ");
        for (int j = 0; j < size; j++) {
            if (hashArray[j] != null) {
                if (hashArray[j].getKey() == -1) {
                    System.out.println(" | " + j + "\t | ## |"); // Sel dihapus
                } else {
                    System.out.println(" | " + j + "\t | "
                            + hashArray[j].getKey() + " |");
                }
            } else {
                System.out.println(" | " + j + "\t | -- |"); // Sel kosong
            }
        }
        System.out.println("");
    }

    // Fungsi hash pertama (posisi awal)
    public int hashFunc1(int key) {
        return key % size;
    }

    // Fungsi hash kedua (jarak langkah/step)
    public int hashFunc2(int key) {
        // Sesuai formula: c - (key % c)
        // Contoh: 5 - (key % 5)
        // Ini akan menghasilkan step 1, 2, 3, 4, atau 5
        return primeConstant - (key % primeConstant);
    }

    /**
     * Method insert dengan Double Hashing
     */
    public void insert(Data item) {
        int key = item.getKey();
        int initialHashVal = hashFunc1(key); // Posisi awal
        int hashVal = initialHashVal;
        int stepSize = hashFunc2(key);     // Jarak langkah

        // Loop untuk mencari sel kosong atau sel 'dihapus'
        for (int i = 0; i < size; i++) {
            if (hashArray[hashVal] == null || hashArray[hashVal].getKey() == -1) {
                hashArray[hashVal] = item;
                return; // Berhasil insert
            }
            // Pindah ke sel berikutnya menggunakan stepSize
            hashVal = (hashVal + stepSize) % size;
        }
        System.out.println("Error: Tabel penuh, tidak bisa insert!");
    }

    /**
     * Method find dengan Double Hashing
     */
    public Data find(int key) {
        int initialHashVal = hashFunc1(key); // Posisi awal
        int hashVal = initialHashVal;
        int stepSize = hashFunc2(key);     // Jarak langkah

        // Loop untuk mencari key
        for (int i = 0; i < size; i++) {
            if (hashArray[hashVal] == null) {
                return null; // Menemukan sel kosong, data pasti tidak ada
            }
            if (hashArray[hashVal].getKey() == key) {
                return hashArray[hashVal]; // Data ditemukan
            }
            // Pindah ke sel berikutnya
            hashVal = (hashVal + stepSize) % size;
        }
        return null; // Sudah berputar 1 tabel, tidak ditemukan
    }

    /**
     * Method delete dengan Double Hashing
     */
    public Data delete(int key) {
        int initialHashVal = hashFunc1(key); // Posisi awal
        int hashVal = initialHashVal;
        int stepSize = hashFunc2(key);     // Jarak langkah

        // Loop untuk mencari key
        for (int i = 0; i < size; i++) {
            if (hashArray[hashVal] == null) {
                return null; // Data tidak ada
            }
            if (hashArray[hashVal].getKey() == key) {
                Data temp = hashArray[hashVal];
                hashArray[hashVal] = nonItem; // Set ke penanda "dihapus"
                return temp;
            }
            // Pindah ke sel berikutnya
            hashVal = (hashVal + stepSize) % size;
        }
        return null; // Data tidak ditemukan
    }
}
