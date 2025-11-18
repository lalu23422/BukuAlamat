package app.model;

import java.util.ArrayList;

public class KontakManager {
    private final ArrayList<Kontak> data = new ArrayList<>();

    public void tambah(Kontak k) { data.add(k); }

    public void ubah(int index, Kontak k) {
        if (index >= 0 && index < data.size()) {
            data.set(index, k);
        }
    }

    public void hapus(int index) {
        if (index >= 0 && index < data.size()) {
            data.remove(index);
        }
    }

    public ArrayList<Kontak> getData() {
        return data;
    }
}
