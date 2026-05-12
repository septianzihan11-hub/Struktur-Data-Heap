class Data:
    def __init__(self, id, nama):
        self.id = id
        self.nama = nama


#min heap
class MinHeap:
    def __init__(self):
        self.heap = []

    def insert(self, d):
        self.heap.append(d)
        self.heapify_up(len(self.heap) - 1)

    def heapify_up(self, i):
        while i > 0:
            parent = (i - 1) // 2

            if self.heap[i].id < self.heap[parent].id:
                self.swap(i, parent)
                i = parent
            else:
                break

    def remove(self):
        if len(self.heap) == 0:
            return None

        root = self.heap[0]
        last = self.heap.pop()

        if len(self.heap) > 0:
            self.heap[0] = last
            self.heapify_down(0)

        return root

    def heapify_down(self, i):
        size = len(self.heap)

        while True:
            left = 2 * i + 1
            right = 2 * i + 2
            smallest = i

            if left < size and self.heap[left].id < self.heap[smallest].id:
                smallest = left

            if right < size and self.heap[right].id < self.heap[smallest].id:
                smallest = right

            if smallest != i:
                self.swap(i, smallest)
                i = smallest
            else:
                break

    def swap(self, a, b):
        self.heap[a], self.heap[b] = self.heap[b], self.heap[a]

    # display ascending
    def display_ascending(self):
        temp = self.heap.copy()

        while len(temp) > 0:

            minimum = temp[0]
            print(f"{minimum.id} - {minimum.nama}")

            if len(temp) == 1:
                temp.pop(0)
            else:
                temp[0] = temp.pop()
                self.heapify_down_temp(temp, 0)

    def heapify_down_temp(self, temp, i):
        size = len(temp)

        while True:
            left = 2 * i + 1
            right = 2 * i + 2
            smallest = i

            if left < size and temp[left].id < temp[smallest].id:
                smallest = left

            if right < size and temp[right].id < temp[smallest].id:
                smallest = right

            if smallest != i:
                temp[i], temp[smallest] = temp[smallest], temp[i]
                i = smallest
            else:
                break


# max heap
class MaxHeap:
    def __init__(self):
        self.heap = []

    def insert(self, d):
        self.heap.append(d)
        self.heapify_up(len(self.heap) - 1)

    def heapify_up(self, i):
        while i > 0:
            parent = (i - 1) // 2

            if self.heap[i].id > self.heap[parent].id:
                self.swap(i, parent)
                i = parent
            else:
                break

    def remove(self):
        if len(self.heap) == 0:
            return None

        root = self.heap[0]
        last = self.heap.pop()

        if len(self.heap) > 0:
            self.heap[0] = last
            self.heapify_down(0)

        return root

    def heapify_down(self, i):
        size = len(self.heap)

        while True:
            left = 2 * i + 1
            right = 2 * i + 2
            largest = i

            if left < size and self.heap[left].id > self.heap[largest].id:
                largest = left

            if right < size and self.heap[right].id > self.heap[largest].id:
                largest = right

            if largest != i:
                self.swap(i, largest)
                i = largest
            else:
                break

    def swap(self, a, b):
        self.heap[a], self.heap[b] = self.heap[b], self.heap[a]

    # display ascending
    def display_descending(self):
        temp = self.heap.copy()

        while len(temp) > 0:

            maximum = temp[0]
            print(f"{maximum.id} - {maximum.nama}")

            if len(temp) == 1:
                temp.pop(0)
            else:
                temp[0] = temp.pop()
                self.heapify_down_temp(temp, 0)

    def heapify_down_temp(self, temp, i):
        size = len(temp)

        while True:
            left = 2 * i + 1
            right = 2 * i + 2
            largest = i

            if left < size and temp[left].id > temp[largest].id:
                largest = left

            if right < size and temp[right].id > temp[largest].id:
                largest = right

            if largest != i:
                temp[i], temp[largest] = temp[largest], temp[i]
                i = largest
            else:
                break


# main

min_heap = MinHeap()
max_heap = MaxHeap()

# data awal
id_data = [
    5288,5993,8689,8043,8699,2156,4457,8938,2618,9033,
    9971,3874,5914,2398,3725,5210,7363,7631,4513,5656,
    6453,8783,8194,9783,3685,4490,8294,8563,1070,5408,
    8258,9309,1138,2751,3258,6402,7921,9781,3818,5204,
    6119,1928,4207,7255,5309,2897,8028,1660,3248,5641,
    7376,3525,4492,7187,1305,6602,8153,3561,5082,7151,
    7524,9178,9817,4304,6820,9151,3482,3316,5192,7572,
    7660,9224,5083,6362,6465,9888,4159,4969,5097,6271,
    9250,3409,4577,6244,8612,4650,6799,9298,4361,4379,
    6928,3195,5741,6852,8147,8902,8967,1302,2363,6861
]

nama_data = [
    "pensil","pulpen","penghapus","buku","sampul","penggaris","kertas","cat","stabilo","mobil",
    "motor","becak","sepeda","kereta","pesawat","perahu","kapal","rakit","kipas","charger",
    "peci","sarung","sajadah","smartphone","jam","televisi","laptop","komputer","mouse","keyboard",
    "tablet","jendela","kaca","pintu","kompor","lemari","kasur","ranjang","bantal","baju",
    "kaos","celana","mukena","jilbab","pigura","antena","kulkas","dispenser","meja","kursi",
    "kemoceng","sapu","gayung","sabun","sikat","shampo","botol","gelas","piring","panci",
    "wajan","blender","galon","cobek","termos","kran","selang","karpet","tikar","keset",
    "sepatu","kaos kaki","jaket","piama","piano","gitar","angklung","suling","toples","parfum",
    "sisir","topi","gunting","pisau","kaleng","tisu","tas","ikat pinggang","korek api","kopi",
    "gula","cabai","wortel","timun","apel","jeruk","tomat","pisang","pepaya","bawang"
]

# INSERT DATA AWAL
for i in range(len(id_data)):
    d = Data(id_data[i], nama_data[i])
    min_heap.insert(d)
    max_heap.insert(d)

# menu
while True:

    print("\n=== MENU HEAP ===")
    print("1. Tambah Data")
    print("2. Tampilkan Ascending (MinHeap)")
    print("3. Tampilkan Descending (MaxHeap)")
    print("4. Hapus MinHeap")
    print("5. Hapus MaxHeap")
    print("0. Keluar")

    pilih = input("Pilih: ")

    # TAMBAH DATA
    if pilih == "1":
        id_baru = int(input("ID: "))
        nama_baru = input("Nama: ")

        d = Data(id_baru, nama_baru)

        min_heap.insert(d)
        max_heap.insert(d)

    # ASCENDING
    elif pilih == "2":
        min_heap.display_ascending()

    # DESCENDING
    elif pilih == "3":
        max_heap.display_descending()

    # HAPUS MIN
    elif pilih == "4":
        minimum = min_heap.remove()

        if minimum:
            print(f"Terhapus (Min): {minimum.id} - {minimum.nama}")
        else:
            print("Heap kosong")

    # HAPUS MAX
    elif pilih == "5":
        maximum = max_heap.remove()

        if maximum:
            print(f"Terhapus (Max): {maximum.id} - {maximum.nama}")
        else:
            print("Heap kosong")

    # KELUAR
    elif pilih == "0":
        print("Program selesai")
        break

    else:
        print("Pilihan tidak valid!")