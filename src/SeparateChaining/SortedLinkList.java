package SeparateChaining;


class SortedLinkList {
    private Link first;      // Referensi ke item pertama

    public SortedLinkList() {
        first = null;
    }

    // Memasukkan link baru ke list dengan menjaga urutan
    public void insert(Link theLink) {
        int key = theLink.getKey();
        Link previous = null;
        Link current = first;

        // Mencari posisi yang tepat
        while (current != null && key > current.getKey()) {
            previous = current;
            current = current.next;
        }

        if (previous == null) { // Jika insert di awal list
            first = theLink;
        } else {                // Jika insert di tengah atau akhir
            previous.next = theLink;
        }
        theLink.next = current; // Menghubungkan link baru ke sisa list
    }

    // Menghapus link berdasarkan key
    public void delete(int key) {
        Link previous = null;
        Link current = first;

        // Mencari link yang akan dihapus
        while (current != null && key != current.getKey()) {
            previous = current;
            current = current.next;
        }

        if (previous == null) { // Jika link ada di awal
            first = first.next;
        } else {                // Jika link ada di tengah atau akhir
            previous.next = current.next;
        }
    }

    // Mencari link berdasarkan key
    public Link find(int key) {
        Link current = first;

        // Mencari link (berhenti jika key > data atau list habis)
        while (current != null && current.getKey() <= key) {
            if (current.getKey() == key) {
                return current; // Ditemukan
            }
            current = current.next;
        }
        return null; // Tidak ditemukan
    }

    // Menampilkan isi list
    public void displayList() {
        System.out.print("List (first-->last) : ");
        Link current = first;
        while (current != null) {
            current.displayLink();
            current = current.next;
        }
        System.out.println("");
    }
}