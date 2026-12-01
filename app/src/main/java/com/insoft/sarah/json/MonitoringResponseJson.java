package com.insoft.sarah.json;

import com.insoft.sarah.model.Monitor;

import java.util.ArrayList;

public class MonitoringResponseJson {
    private int totalguru;
    private int totalterlambat;
    private int totalcepatpulang;
    private int totaltidakmasuk;

    private ArrayList<Monitor> listabsen = new ArrayList<>();
    private ArrayList<Monitor> listterlambat = new ArrayList<>();
    private ArrayList<Monitor> listcepatpulang = new ArrayList<>();
    private ArrayList<Monitor> listtidakmasuk = new ArrayList<>();

    public int getTotalguru() {
        return totalguru;
    }

    public void setTotalguru(int totalguru) {
        this.totalguru = totalguru;
    }

    public int getTotalterlambat() {
        return totalterlambat;
    }

    public void setTotalterlambat(int totalterlambat) {
        this.totalterlambat = totalterlambat;
    }

    public int getTotalcepatpulang() {
        return totalcepatpulang;
    }

    public void setTotalcepatpulang(int totalcepatpulang) {
        this.totalcepatpulang = totalcepatpulang;
    }

    public int getTotaltidakmasuk() {
        return totaltidakmasuk;
    }

    public void setTotaltidakmasuk(int totaltidakmasuk) {
        this.totaltidakmasuk = totaltidakmasuk;
    }

    public ArrayList<Monitor> getListabsen() {
        return listabsen;
    }

    public void setListabsen(ArrayList<Monitor> listabsen) {
        this.listabsen = listabsen;
    }

    public ArrayList<Monitor> getListterlambat() {
        return listterlambat;
    }

    public void setListterlambat(ArrayList<Monitor> listterlambat) {
        this.listterlambat = listterlambat;
    }

    public ArrayList<Monitor> getListcepatpulang() {
        return listcepatpulang;
    }

    public void setListcepatpulang(ArrayList<Monitor> listcepatpulang) {
        this.listcepatpulang = listcepatpulang;
    }

    public ArrayList<Monitor> getListtidakmasuk() {
        return listtidakmasuk;
    }

    public void setListtidakmasuk(ArrayList<Monitor> listtidakmasuk) {
        this.listtidakmasuk = listtidakmasuk;
    }
}
