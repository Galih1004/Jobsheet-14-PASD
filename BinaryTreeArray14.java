public class BinaryTreeArray14 {
    Mahasiswa14[] dataMahasiswa;
    int idxLast;

    public BinaryTreeArray14() {
        this.dataMahasiswa = new Mahasiswa14[10];
    }

    // ===================== POPULATE DATA (Praktikum 2) =====================
    void populateData(Mahasiswa14 dataMhs[], int idxLast) {
        this.dataMahasiswa = dataMhs;
        this.idxLast = idxLast;
    }

    // ===================== TRAVERSE IN ORDER (Praktikum 2) =====================
    void traverseInOrder(int idxStart) {
        if (idxStart <= idxLast) {
            if (dataMahasiswa[idxStart] != null) {
                traverseInOrder(2 * idxStart + 1);
                dataMahasiswa[idxStart].tampilInformasi();
                traverseInOrder(2 * idxStart + 2);
            }
        }
    }

    // ===================== ADD (Tugas 4) =====================
    public void add(Mahasiswa14 data) {
        for (int i = 0; i < dataMahasiswa.length; i++) {
            if (dataMahasiswa[i] == null) {
                dataMahasiswa[i] = data;
                if (i > idxLast) {
                    idxLast = i;
                }
                return;
            }
        }
        // Array penuh, perbesar kapasitas
        Mahasiswa14[] newData = new Mahasiswa14[dataMahasiswa.length * 2];
        System.arraycopy(dataMahasiswa, 0, newData, 0, dataMahasiswa.length);
        dataMahasiswa = newData;
        dataMahasiswa[idxLast + 1] = data;
        idxLast++;
    }

    // ===================== TRAVERSE PRE ORDER (Tugas 4) =====================
    void traversePreOrder(int idxStart) {
        if (idxStart <= idxLast) {
            if (dataMahasiswa[idxStart] != null) {
                dataMahasiswa[idxStart].tampilInformasi();
                traversePreOrder(2 * idxStart + 1);
                traversePreOrder(2 * idxStart + 2);
            }
        }
    }
}