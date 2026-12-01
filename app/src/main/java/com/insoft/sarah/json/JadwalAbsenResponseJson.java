
package com.insoft.sarah.json;

import com.insoft.sarah.model.JadwalAbsensi;
import java.util.ArrayList;
import java.util.List;

public class JadwalAbsenResponseJson {

    private String status;
    private List<JadwalAbsensi> data = new ArrayList<>();

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<JadwalAbsensi> getData() {
        return data;
    }

    public void setData(List<JadwalAbsensi> data) {
        this.data = data;
    }
}
