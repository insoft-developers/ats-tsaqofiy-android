package com.insoft.sarah.json;

import com.insoft.sarah.model.RiwayatAbsensi;

import java.util.ArrayList;
import java.util.List;

public class RiwayatAbsensiResponseJson {
    private Boolean success;
    private String message;
    private int bulan;
    private int tahun;
    private List<RiwayatAbsensi> data = new ArrayList<>();

    public Boolean getSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public int getBulan() {
        return bulan;
    }

    public int getTahun() {
        return tahun;
    }

    public List<RiwayatAbsensi> getData() {
        return data;
    }
}
