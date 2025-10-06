package com.gudang.model;

import javafx.beans.property.*;

public class Barang {
    private final StringProperty nama;
    private final IntegerProperty jumlah;

    public Barang(String nama, int jumlah) {
        this.nama = new SimpleStringProperty(nama);
        this.jumlah = new SimpleIntegerProperty(jumlah);
    }

    public String getNama() {
        return nama.get();
    }

    public void setNama(String nama) {
        this.nama.set(nama);
    }

    public StringProperty namaProperty() {
        return nama;
    }

    public int getJumlah() {
        return jumlah.get();
    }

    public void setJumlah(int jumlah) {
        this.jumlah.set(jumlah);
    }

    public IntegerProperty jumlahProperty() {
        return jumlah;
    }
}