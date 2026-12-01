package com.insoft.sarah.json;

import com.insoft.sarah.model.Impal;

import java.util.List;

public class ImpalSayaResponseJson {
    private Boolean success;
    private String message;
    private List<Impal> data;

    public Boolean getSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public List<Impal> getData() {
        return data;
    }
}
