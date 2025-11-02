package SeparateChaining;

class HashTable {
    private SortedLinkList[] hashArray; // Array berisi linked list
    private int size;

    public HashTable(int size) {
        this.size = size;
        hashArray = new SortedLinkList[size];

        // Menginisialisasi setiap elemen array dengan objek SortedLinkList baru
        for (int i = 0; i < size; i++) {
            hashArray[i] = new SortedLinkList();
        }
    }

    // Menampilkan isi hash table
    public void displayTable() {
        System.out.println("Table: ");
        for (int j = 0; j < size; j++) {
            System.out.print(" " + j + ". "); // Menampilkan nomor indeks
            hashArray[j].displayList();       // Menampilkan list di indeks tsb
        }
    }

    // Fungsi hash (menentukan indeks)
    public int hashFunc(int key) {
        return key % size;
    }

    // Memasukkan data baru
    public void insert(int data) {
        Link theLink = new Link(data);
        int key = theLink.getKey();
        int hashVal = hashFunc(key);
        // Memasukkan link ke linked list pada indeks yang sesuai
        hashArray[hashVal].insert(theLink);
    }

    // Menghapus data berdasarkan key
    public void delete(int key) {
        int hashVal = hashFunc(key);
        // Mendelegasikan penghapusan ke method delete milik SortedLinkList
        hashArray[hashVal].delete(key);
    }

    // Mencari data berdasarkan key
    public Link find(int key) {
        int hashVal = hashFunc(key);
        // Mendelegasikan pencarian ke method find milik SortedLinkList
        Link theLink = hashArray[hashVal].find(key);
        return theLink;
    }
}