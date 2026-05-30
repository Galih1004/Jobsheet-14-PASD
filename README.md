Tugas Praktikum

Tugas 1 – addRekursif()
Menambahkan node BST secara rekursif. Jika IPK lebih kecil masuk ke kiri, jika lebih besar masuk ke kanan, hingga menemukan posisi kosong (null).
Tugas 2 – cariMinIPK() dan cariMaxIPK()
Memanfaatkan sifat BST: nilai minimum selalu di node paling kiri, nilai maksimum di node paling kanan.
Tugas 3 – tampilMahasiswaIPKdiAtas(double ipkBatas)
Traversal in-order rekursif, hanya mencetak node yang IPK-nya lebih besar dari ipkBatas. Hasilnya otomatis terurut.
Tugas 4 – add() dan traversePreOrder() pada BinaryTreeArray

add() → menyimpan data ke slot null pertama yang tersedia di array.
traversePreOrder() → cetak node → rekursi ke 2*i+1 (kiri) → rekursi ke 2*i+2 (kanan).

Jawaban Pertanyaan Percobaan
Praktikum 1

BST lebih efektif karena setiap langkah pencarian mengeliminasi setengah tree (O log n), sedangkan binary tree biasa harus mengunjungi semua node (O n).
left menunjuk anak dengan IPK lebih kecil, right menunjuk anak dengan IPK lebih besar.
root adalah titik masuk ke seluruh tree. Saat pertama dibuat, nilainya null (tree kosong).
Node baru langsung dijadikan root karena tree masih kosong.
parent = current menyimpan induk sebelum bergerak turun, agar node baru bisa disambungkan ke induknya saat slot kosong ditemukan.
Saat node punya 2 anak, getSuccessor() mencari node terkecil di sub-tree kanan (in-order successor) lalu menempatkannya menggantikan node yang dihapus, sehingga properti BST tetap terjaga.

Praktikum 2

dataMahasiswa[] menyimpan semua node; idxLast menjadi batas atas rekursi agar tidak keluar dari array.
populateData() mengisi array tree sekaligus dari luar class.
traverseInOrder() menampilkan data terurut dari IPK terkecil ke terbesar.
Node di indeks 2 → left child di indeks 5, right child di indeks 6.
idxLast = 6 memberi tahu tree bahwa data valid hanya sampai indeks 6 (7 mahasiswa).
Rumus 2*i+1 dan 2*i+2 adalah pemetaan standar pohon biner ke array (0-indexed), menggantikan pointer left/right tanpa perlu alokasi memori tambahan.