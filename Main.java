import java.util.ArrayList;
import java.util.Scanner;

class Data {
    int id;
    String nama;

    Data(int id, String nama) {
        this.id = id;
        this.nama = nama;
    }
}

// min heap
class MinHeap {
    ArrayList<Data> heap = new ArrayList<>();

    void insert(Data d) {
        heap.add(d);
        heapifyUp(heap.size() - 1);
    }

    void heapifyUp(int i) {
        while (i > 0) {
            int parent = (i - 1) / 2;
            if (heap.get(i).id < heap.get(parent).id) {
                swap(i, parent);
                i = parent;
            } else
                break;
        }
    }

    Data remove() {
        if (heap.isEmpty())
            return null;

        Data root = heap.get(0);
        Data last = heap.remove(heap.size() - 1);

        if (!heap.isEmpty()) {
            heap.set(0, last);
            heapifyDown(0);
        }
        return root;
    }

    void heapifyDown(int i) {
        int size = heap.size();

        while (true) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;
            int smallest = i;

            if (left < size && heap.get(left).id < heap.get(smallest).id)
                smallest = left;

            if (right < size && heap.get(right).id < heap.get(smallest).id)
                smallest = right;

            if (smallest != i) {
                swap(i, smallest);
                i = smallest;
            } else
                break;
        }
    }

    void swap(int a, int b) {
        Data temp = heap.get(a);
        heap.set(a, heap.get(b));
        heap.set(b, temp);
    }

    void displayAscending() {
        ArrayList<Data> temp = new ArrayList<>(heap);

        while (!temp.isEmpty()) {

            Data min = temp.get(0);
            System.out.println(min.id + " - " + min.nama);
            if (temp.size() == 1) {
                temp.remove(0);
            } else {
                temp.set(0, temp.remove(temp.size() - 1));
                heapifyDownTemp(temp, 0);
            }
        }
    }

    void heapifyDownTemp(ArrayList<Data> temp, int i) {
        int size = temp.size();

        while (true) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;
            int smallest = i;

            if (left < size && temp.get(left).id < temp.get(smallest).id)
                smallest = left;

            if (right < size && temp.get(right).id < temp.get(smallest).id)
                smallest = right;

            if (smallest != i) {
                Data t = temp.get(i);
                temp.set(i, temp.get(smallest));
                temp.set(smallest, t);
                i = smallest;
            } else
                break;
        }
    }
}

// max heap
class MaxHeap {
    ArrayList<Data> heap = new ArrayList<>();

    void insert(Data d) {
        heap.add(d);
        heapifyUp(heap.size() - 1);
    }

    void heapifyUp(int i) {
        while (i > 0) {
            int parent = (i - 1) / 2;
            if (heap.get(i).id > heap.get(parent).id) {
                swap(i, parent);
                i = parent;
            } else
                break;
        }
    }

    Data remove() {
        if (heap.isEmpty())
            return null;

        Data root = heap.get(0);
        Data last = heap.remove(heap.size() - 1);

        if (!heap.isEmpty()) {
            heap.set(0, last);
            heapifyDown(0);
        }
        return root;
    }

    void heapifyDown(int i) {
        int size = heap.size();

        while (true) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;
            int largest = i;

            if (left < size && heap.get(left).id > heap.get(largest).id)
                largest = left;

            if (right < size && heap.get(right).id > heap.get(largest).id)
                largest = right;

            if (largest != i) {
                swap(i, largest);
                i = largest;
            } else
                break;
        }
    }

    void swap(int a, int b) {
        Data temp = heap.get(a);
        heap.set(a, heap.get(b));
        heap.set(b, temp);
    }

    void displayDescending() {
        ArrayList<Data> temp = new ArrayList<>(heap);

        while (!temp.isEmpty()) {

            Data max = temp.get(0);
            System.out.println(max.id + " - " + max.nama);
            if (temp.size() == 1) {
                temp.remove(0);
            } else {
                temp.set(0, temp.remove(temp.size() - 1));
                heapifyDownTemp(temp, 0);
            }
        }
    }

    void heapifyDownTemp(ArrayList<Data> temp, int i) {
        int size = temp.size();

        while (true) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;
            int largest = i;

            if (left < size && temp.get(left).id > temp.get(largest).id)
                largest = left;

            if (right < size && temp.get(right).id > temp.get(largest).id)
                largest = right;

            if (largest != i) {
                Data t = temp.get(i);
                temp.set(i, temp.get(largest));
                temp.set(largest, t);
                i = largest;
            } else
                break;
        }
    }
}

// main
public class Main {
    public static void main(String[] args) {

        MinHeap minHeap = new MinHeap();
        MaxHeap maxHeap = new MaxHeap();
        Scanner input = new Scanner(System.in);

        // 🔥 DATA AWAL (dari file kamu)
        int[] id = { 5288, 5993, 8689, 8043, 8699, 2156, 4457, 8938, 2618, 9033, 9971, 3874, 5914, 2398, 3725,
                5210, 7363, 7631, 4513, 5656, 6453, 8783, 8194, 9783, 3685, 4490, 8294, 8563, 1070, 5408, 8258, 9309,
                1138, 2751, 3258, 6402, 7921, 9781, 3818, 5204, 6119, 1928, 4207, 7255, 5309, 2897, 8028, 1660, 3248,
                5641, 7376, 3525, 4492, 7187, 1305, 6602, 8153, 3561, 5082, 7151, 7524, 9178, 9817, 4304, 6820, 9151,
                3482, 3316, 5192, 7572, 7660, 9224, 5083, 6362, 6465, 9888, 4159, 4969, 5097, 6271, 9250, 3409, 4577,
                6244, 8612, 4650, 6799, 9298, 4361, 4379, 6928, 3195, 5741, 6852, 8147, 8902, 8967, 1302, 2363, 6861 };

        String[] nama = { "pensil", "pulpen", "penghapus", "buku", "sampul", "penggaris", "kertas", "cat", "stabilo",
                "mobil",
                "motor", "becak", "sepeda", "kereta", "pesawat", "perahu", "kapal", "rakit", "kipas", "charger",
                "peci", "sarung", "sajadah", "smartphone", "jam", "televisi", "laptop", "komputer", "mouse", "keyboard",
                "tablet", "jendela", "kaca", "pintu", "kompor", "lemari", "kasur", "ranjang", "bantal", "baju",
                "kaos", "celana", "mukena", "jilbab", "pigura", "antena", "kulkas", "dispenser", "meja", "kursi",
                "kemoceng", "sapu", "gayung", "sabun", "sikat", "shampo", "botol", "gelas", "piring", "panci",
                "wajan", "blender", "galon", "cobek", "termos", "kran", "selang", "karpet", "tikar", "keset",
                "sepatu", "kaos kaki", "jaket", "piama", "piano", "gitar", "angklung", "suling", "toples", "parfum",
                "sisir", "topi", "gunting", "pisau", "kaleng", "tisu", "tas", "ikat pinggang", "korek api", "kopi",
                "gula", "cabai", "wortel", "timun", "apel", "jeruk", "tomat", "pisang", "pepaya", "bawang" };

        for (int i = 0; i < id.length; i++) {
            Data d = new Data(id[i], nama[i]);
            minHeap.insert(d);
            maxHeap.insert(d);
        }

        int pilih;
        do {
            System.out.println("\n=== MENU HEAP ===");
            System.out.println("1. Tambah Data");
            System.out.println("2. Tampilkan Ascending (MinHeap)");
            System.out.println("3. Tampilkan Descending (MaxHeap)");
            System.out.println("4. Hapus MinHeap");
            System.out.println("5. Hapus MaxHeap");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            pilih = input.nextInt();

            switch (pilih) {
                case 1:
                    System.out.print("ID: ");
                    int idBaru = input.nextInt();
                    input.nextLine();
                    System.out.print("Nama: ");
                    String namaBaru = input.nextLine();
                    Data d = new Data(idBaru, namaBaru);
                    minHeap.insert(d);
                    maxHeap.insert(d);
                    break;

                case 2:
                    minHeap.displayAscending();
                    break;

                case 3:
                    maxHeap.displayDescending();
                    break;

                case 4:
                    Data min = minHeap.remove();
                    if (min != null)
                        System.out.println("Terhapus (Min): " + min.id);
                    break;

                case 5:
                    Data max = maxHeap.remove();
                    if (max != null)
                        System.out.println("Terhapus (Max): " + max.id);
                    break;

            }

        } while (pilih != 0);
    }
}