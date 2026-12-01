package com.insoft.sarah.json;



import com.insoft.sarah.model.Izin;

import java.util.ArrayList;
import java.util.List;

public class IzinDetailResponseJson {
    private String resultcode;
    private List<Izin> data = new ArrayList<>();

    public String getResultcode() {
        return resultcode;
    }

    public void setResultcode(String resultcode) {
        this.resultcode = resultcode;
    }

    public List<Izin> getData() {
        return data;
    }

    public void setData(List<Izin> data) {
        this.data = data;
    }
}
