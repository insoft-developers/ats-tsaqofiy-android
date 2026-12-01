package com.insoft.sarah.json;

import com.insoft.sarah.model.Profil;

public class ProfilResponseJson {

    private String status;
    private String message;
    private Profil data;

    public String getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public Profil getData() {
        return data;
    }
}