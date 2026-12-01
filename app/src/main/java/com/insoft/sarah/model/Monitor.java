package com.insoft.sarah.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class Monitor implements Serializable {
    @Expose
    @SerializedName("id")
    private int id;

    @Expose
    @SerializedName("id_jadwal")
    private int id_jadwal;

    @Expose
    @SerializedName("id_guru")
    private int id_guru;

    @Expose
    @SerializedName("id_studi")
    private int id_studi;

    @Expose
    @SerializedName("jam_masuk")
    private String jam_masuk;

    @Expose
    @SerializedName("jam_keluar")
    private String jam_keluar;

    @Expose
    @SerializedName("guru_masuk")
    private String guru_masuk;

    @Expose
    @SerializedName("guru_keluar")
    private String guru_keluar;

    @Expose
    @SerializedName("tanggal")
    private String tanggal;

    @Expose
    @SerializedName("tanggal_keluar")
    private String tanggal_keluar;

    @Expose
    @SerializedName("hari")
    private String hari;

    @Expose
    @SerializedName("status")
    private String status;

    @Expose
    @SerializedName("keterangan")
    private String keterangan;

    @Expose
    @SerializedName("guru")
    private String guru;

    @Expose
    @SerializedName("kelas")
    private String kelas;

    @Expose
    @SerializedName("bidang_studi")
    private String bidang_studi;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId_jadwal() {
        return id_jadwal;
    }

    public void setId_jadwal(int id_jadwal) {
        this.id_jadwal = id_jadwal;
    }

    public int getId_guru() {
        return id_guru;
    }

    public void setId_guru(int id_guru) {
        this.id_guru = id_guru;
    }

    public int getId_studi() {
        return id_studi;
    }

    public void setId_studi(int id_studi) {
        this.id_studi = id_studi;
    }

    public String getJam_masuk() {
        return jam_masuk;
    }

    public void setJam_masuk(String jam_masuk) {
        this.jam_masuk = jam_masuk;
    }

    public String getJam_keluar() {
        return jam_keluar;
    }

    public void setJam_keluar(String jam_keluar) {
        this.jam_keluar = jam_keluar;
    }

    public String getGuru_masuk() {
        return guru_masuk;
    }

    public void setGuru_masuk(String guru_masuk) {
        this.guru_masuk = guru_masuk;
    }

    public String getGuru_keluar() {
        return guru_keluar;
    }

    public void setGuru_keluar(String guru_keluar) {
        this.guru_keluar = guru_keluar;
    }

    public String getTanggal() {
        return tanggal;
    }

    public void setTanggal(String tanggal) {
        this.tanggal = tanggal;
    }

    public String getTanggal_keluar() {
        return tanggal_keluar;
    }

    public void setTanggal_keluar(String tanggal_keluar) {
        this.tanggal_keluar = tanggal_keluar;
    }

    public String getHari() {
        return hari;
    }

    public void setHari(String hari) {
        this.hari = hari;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }

    public String getGuru() {
        return guru;
    }

    public void setGuru(String guru) {
        this.guru = guru;
    }

    public String getKelas() {
        return kelas;
    }

    public void setKelas(String kelas) {
        this.kelas = kelas;
    }

    public String getBidang_studi() {
        return bidang_studi;
    }

    public void setBidang_studi(String bidang_studi) {
        this.bidang_studi = bidang_studi;
    }
}
