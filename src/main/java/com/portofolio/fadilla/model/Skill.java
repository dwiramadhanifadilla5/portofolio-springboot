package com.portofolio.fadilla.model;

public class Skill {

    private String nama;
    private String tingkat;

    public Skill() {
    }

    public Skill(String nama, String tingkat) {
        this.nama = nama;
        this.tingkat = tingkat;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getTingkat() {
        return tingkat;
    }

    public void setTingkat(String tingkat) {
        this.tingkat = tingkat;
    }
}

