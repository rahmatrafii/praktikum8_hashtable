package praktikum.quadratic_prob;

// File: HashTable.java
public class HashTable {
    private Data[] hashArray;
    private int size;
    private Data nonItem; // Penanda untuk sel yang sudah dihapus

    public HashTable(int size) {
        this.size = size;
        hashArray = new Data[size];
        nonItem = new Data(-1); // Item "dummy" untuk menandai penghapusan
    }

    public void displayTable() {
        System.out.println("Table: ");
        for (int j = 0; j < size; j++) {
            if (hashArray[j] != null) {
                // Tampilkan '##' untuk sel yang dihapus (nonItem)
                if (hashArray[j].getKey() == -1) {
                    System.out.println(" | " + j + "\t | ## |");
                } else {
                    System.out.println(" | " + j + "\t | "
                            + hashArray[j].getKey() + " |");
                }
            } else {
                System.out.println(" | " + j + "\t | -- |");
            }
        }
        System.out.println("");
    }

    public int hashFunc(int key) {
        return key % size;
    }

    /**
     * Method insert dengan Quadratic Probing
     */
    public void insert(int data) {
        Data item = new Data(data);
        int key = item.getKey();
        int initialHashVal = hashFunc(key); // Simpan hash awal
        int hashVal = initialHashVal;
        int i = 1; // Inisialisasi step kuadrat (i^2)

        // Loop selama sel terisi (bukan null) DAN bukan sel yang dihapus
        while (hashArray[hashVal] != null && hashArray[hashVal].getKey() != -1) {
            // Hitung probe berikutnya: x + 1^2, x + 2^2, x + 3^2, ...
            hashVal = (initialHashVal + i * i) % size;
            i++;

            // Mencegah infinite loop jika tabel penuh
            if (i > size) {
                System.out.println("Error: Tabel penuh, tidak bisa insert!");
                return;
            }
        }
        hashArray[hashVal] = item;
    }

    /**
     * Method find dengan Quadratic Probing
     */
    public Data find(int key) {
        int initialHashVal = hashFunc(key); // Simpan hash awal
        int hashVal = initialHashVal;
        int i = 1; // Inisialisasi step kuadrat (i^2)

        // Loop selama sel TIDAK KOSONG (null)
        while (hashArray[hashVal] != null) {
            // Cek apakah key cocok
            if (hashArray[hashVal].getKey() == key) {
                return hashArray[hashVal]; // Ditemukan!
            }

            // Hitung probe berikutnya
            hashVal = (initialHashVal + i * i) % size;
            i++;

            // Jika kita sudah mencari sebanyak ukuran tabel, data tidak ada
            if (i > size) {
                return null;
            }
        }
        return null; // Gagal, menemukan sel kosong (null)
    }

    /**
     * Method delete dengan Quadratic Probing
     */
    public Data delete(int key) {
        int initialHashVal = hashFunc(key); // Simpan hash awal
        int hashVal = initialHashVal;
        int i = 1; // Inisialisasi step kuadrat (i^2)

        // Loop selama sel TIDAK KOSONG (null)
        while (hashArray[hashVal] != null) {
            // Cek apakah key cocok
            if (hashArray[hashVal].getKey() == key) {
                Data temp = hashArray[hashVal];
                hashArray[hashVal] = nonItem; // Set ke penanda "dihapus"
                return temp;
            }

            // Hitung probe berikutnya
            hashVal = (initialHashVal + i * i) % size;
            i++;

            if (i > size) {
                return null; // Gagal, data tidak ditemukan
            }
        }
        return null; // Gagal, menemukan sel kosong (null)
    }
}
