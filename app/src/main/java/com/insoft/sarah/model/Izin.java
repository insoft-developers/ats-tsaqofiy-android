package com.insoft.sarah.model;

public class Izin {
    private int id;
    private String tanggal;
    private String tanggalformat;
    private int id_guru;
    private String nama_guru;
    private String tgl_izin_awal;
    private String tgl_izin_akhir;
    private String jenis_izin;
    private String keterangan;
    private int status;
    private String gambar;

    public String getTanggalformat() {
        return tanggalformat;
    }

    public void setTanggalformat(String tanggalformat) {
        this.tanggalformat = tanggalformat;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTanggal() {
        return tanggal;
    }

    public void setTanggal(String tanggal) {
        this.tanggal = tanggal;
    }

    public int getId_guru() {
        return id_guru;
    }

    public void setId_guru(int id_guru) {
        this.id_guru = id_guru;
    }

    public String getNama_guru() {
        return nama_guru;
    }

    public void setNama_guru(String nama_guru) {
        this.nama_guru = nama_guru;
    }

    public String getTgl_izin_awal() {
        return tgl_izin_awal;
    }

    public void setTgl_izin_awal(String tgl_izin_awal) {
        this.tgl_izin_awal = tgl_izin_awal;
    }

    public String getTgl_izin_akhir() {
        return tgl_izin_akhir;
    }

    public void setTgl_izin_akhir(String tgl_izin_akhir) {
        this.tgl_izin_akhir = tgl_izin_akhir;
    }

    public String getJenis_izin() {
        return jenis_izin;
    }

    public void setJenis_izin(String jenis_izin) {
        this.jenis_izin = jenis_izin;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getGambar() {
        return gambar;
    }

    public void setGambar(String gambar) {
        this.gambar = gambar;
    }
}
