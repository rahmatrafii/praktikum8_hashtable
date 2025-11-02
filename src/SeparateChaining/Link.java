package SeparateChaining;

public class Link {
    private int iData;       // Data item (juga sebagai key)
    public Link next;        // Referensi ke link berikutnya

    public Link(int iData) {
        this.iData = iData;
    }

    public int getKey() {
        return iData;
    }

    public void displayLink() {
        System.out.print(iData + " ");
    }
}

