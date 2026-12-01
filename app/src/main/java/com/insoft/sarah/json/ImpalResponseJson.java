package com.insoft.sarah.json;

import com.insoft.sarah.model.Impal;

import java.util.ArrayList;
import java.util.List;

public class ImpalResponseJson {
    private String status;
    private String pesan;
    private int total;
    private List<Impal> data = new ArrayList<>();

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPesan() {
        return pesan;
    }

    public void setPesan(String pesan) {
        this.pesan = pesan;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public List<Impal> getData() {
        return data;
    }

    public void setData(List<Impal> data) {
        this.data = data;
    }
}
