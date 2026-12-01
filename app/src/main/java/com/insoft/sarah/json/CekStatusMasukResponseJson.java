package com.insoft.sarah.json;

import com.insoft.sarah.model.DaftarPelajaran;

import java.util.ArrayList;
import java.util.List;

public class CekStatusMasukResponseJson {
    private String status;
    private int sudah_absen;
    private String hari;
    private String tanggal;

    private List<DaftarPelajaran> data = new ArrayList<>();


    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getSudah_absen() {
        return sudah_absen;
    }

    public void setSudah_absen(int sudah_absen) {
        this.sudah_absen = sudah_absen;
    }

    public String getHari() {
        return hari;
    }

    public void setHari(String hari) {
        this.hari = hari;
    }

    public String getTanggal() {
        return tanggal;
    }

    public void setTanggal(String tanggal) {
        this.tanggal = tanggal;
    }

    public List<DaftarPelajaran> getData() {
        return data;
    }

    public void setData(List<DaftarPelajaran> data) {
        this.data = data;
    }
}
