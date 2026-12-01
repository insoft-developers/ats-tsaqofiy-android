package com.insoft.sarah.json;

import com.insoft.sarah.model.RiwayatImpal;

import java.util.ArrayList;
import java.util.List;

public class RiwayatImpalResponseJson {
    private Boolean success;
    private String message;
    private int bulan;
    private int tahun;
    private List<RiwayatImpal> data = new ArrayList<>();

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

    public List<RiwayatImpal> getData() {
        return data;
    }
}
