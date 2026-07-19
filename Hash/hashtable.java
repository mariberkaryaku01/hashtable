class hash {
    int key;
    String value;
    hash next;
//kelas untuk tempat data

    public hash (int inputkey, String inputvalue){
        key = inputkey;
        value = inputvalue;
        next = null; 

    }

}

//kelas hashtable dengan ukuran awal array 10
public class hashtable {
    private hash[] table;
    private int kapasitas = 10; //ukuran awal array 10

    public hashtable () {
        table = new hash[kapasitas];
    }

    // fungsi hash rumus modulo/sisa pembagian
    private int hitunganhash(int key) {
        return key % kapasitas;
    }

    // memasukkan data indeks dan hashbaru
    public void insert(int key, String value) {
        int indeks = hitunganhash(key);
        hash hashbaru = new hash(key, value);

        if (table[indeks] == null) {
            table[indeks] = hashbaru;
        } else {
            // Kalau indeks penuh, cari indeks terakhir
            hash temp = table[indeks];
            while (temp.next != null) {
                temp = temp.next;
            }
            // meletakkan hash pada bagian ujung indeks
            temp.next = hashbaru;
        }
    }      

    // untuk remove data
    public void remove(int key) {
        int indeks = hitunganhash(key);
        hash temp = table[indeks];
        hash prev = null;

        while (temp != null && temp.key != key) {
            prev = temp;
            temp = temp.next;
        }

        if (temp == null) return;

        if (prev == null) {
            table[indeks] = temp.next;
        } else {
            prev.next = temp.next;
        }
    }

// untuk mencari nilai berdasarkan key
    public String search(int key) {
        int indeks = hitunganhash(key);
        hash temp = table[indeks];

        // Telusuri value di linked list pada indeks tersebut
        while (temp != null) {
            if (temp.key == key) {
                return temp.value; // Jika ketemu, letakkan value nya
            }
            temp = temp.next; // Geser ke key berikutnya
        }
        return "Tidak ditemukan"; // Jika tidak ditemukan maka cetak tidak ditemukan
        }

// Untuk cetak hashtable
    public void cetak() {
        for (int i = 0; i < kapasitas; i++) {
            System.out.print("Indeks " + i + ": ");
            hash temp = table[i];
            
            if (temp == null) {
                System.out.print("Kosong");
            } else {
                // proses loop untuk memunculkan isi list
                while (temp != null) {
                    System.out.print("[" + temp.key + ": " + temp.value + "]");
                    if (temp.next != null) {
                        System.out.print(" -> ");
                    }
                    temp = temp.next;
                }
            }
            System.out.println();
        }
    }

// Untuk ujicoba
    public static void main(String[] args) {
        hashtable ht = new hashtable();

        System.out.println("=== INPUT DATA ===");
        // Menggunakan angka dari soal untuk simulasi input
        ht.insert(43, "data 43");
        ht.insert(22, "data 22");
        ht.insert(1, "data 1");
        ht.insert(12, "data 12"); // Tabrakan dengan 22 di indeks 2 (12 % 10 = 2)
        ht.insert(32, "data 32"); // Tabrakan di indeks 2 (32 % 10 = 2)
        ht.cetak();
        System.out.println();

        System.out.println("=== CARI DATA ===");
        System.out.println("Cari key 12: " + ht.search(12));
        System.out.println("Cari key 72: " + ht.search(72));
        System.out.println();

        System.out.println("=== HAPUS DATA 12 ===");
        ht.remove(12);
        ht.cetak();
    }
}
