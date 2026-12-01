package com.insoft.sarah.model;

import java.io.Serializable;

public class DaftarPelajaran implements Serializable {

    private int id;
    private int id_kelas;
    private int id_studi;
    private int id_guru;

    private String hari;
    private String jam_masuk;
    private String jam_keluar;

    private String nama_guru;
    private String nama_kelas;
    private String nama_studi;

    private String status_pelajaran;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId_kelas() {
        return id_kelas;
    }

    public void setId_kelas(int id_kelas) {
        this.id_kelas = id_kelas;
    }

    public int getId_studi() {
        return id_studi;
    }

    public void setId_studi(int id_studi) {
        this.id_studi = id_studi;
    }

    public int getId_guru() {
        return id_guru;
    }

    public void setId_guru(int id_guru) {
        this.id_guru = id_guru;
    }

    public String getHari() {
        return hari;
    }

    public void setHari(String hari) {
        this.hari = hari;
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

    public String getNama_guru() {
        return nama_guru;
    }

    public void setNama_guru(String nama_guru) {
        this.nama_guru = nama_guru;
    }

    public String getNama_kelas() {
        return nama_kelas;
    }

    public void setNama_kelas(String nama_kelas) {
        this.nama_kelas = nama_kelas;
    }

    public String getNama_studi() {
        return nama_studi;
    }

    public void setNama_studi(String nama_studi) {
        this.nama_studi = nama_studi;
    }

    public String getStatus_pelajaran() {
        return status_pelajaran;
    }

    public void setStatus_pelajaran(String status_pelajaran) {
        this.status_pelajaran = status_pelajaran;
    }
}
