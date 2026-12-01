package com.insoft.sarah.model;

public class JadwalAbsensi {

    private int id;
    private String nama_jadwal;
    private String keterangan;

    private String jam_masuk;
    private String jam_pulang;
    private String jam_masuk_awal;
    private String jam_masuk_akhir;
    private String jam_pulang_awal;
    private String jam_pulang_akhir;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNama_jadwal() {
        return nama_jadwal;
    }

    public void setNama_jadwal(String nama_jadwal) {
        this.nama_jadwal = nama_jadwal;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }

    public String getJam_masuk() {
        return jam_masuk;
    }

    public void setJam_masuk(String jam_masuk) {
        this.jam_masuk = jam_masuk;
    }

    public String getJam_pulang() {
        return jam_pulang;
    }

    public void setJam_pulang(String jam_pulang) {
        this.jam_pulang = jam_pulang;
    }

    public String getJam_masuk_awal() {
        return jam_masuk_awal;
    }

    public void setJam_masuk_awal(String jam_masuk_awal) {
        this.jam_masuk_awal = jam_masuk_awal;
    }

    public String getJam_masuk_akhir() {
        return jam_masuk_akhir;
    }

    public void setJam_masuk_akhir(String jam_masuk_akhir) {
        this.jam_masuk_akhir = jam_masuk_akhir;
    }

    public String getJam_pulang_awal() {
        return jam_pulang_awal;
    }

    public void setJam_pulang_awal(String jam_pulang_awal) {
        this.jam_pulang_awal = jam_pulang_awal;
    }

    public String getJam_pulang_akhir() {
        return jam_pulang_akhir;
    }

    public void setJam_pulang_akhir(String jam_pulang_akhir) {
        this.jam_pulang_akhir = jam_pulang_akhir;
    }
}
