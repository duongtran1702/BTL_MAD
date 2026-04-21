package com.example.btl_mad.model;

public class TuVung {
    private String maTu;
    private String tu;
    private String nghia;
    private String phatAm;
    private String viDu;
    private String maChuDe;

    public TuVung() {
    }

    public TuVung(String maTu, String tu, String nghia, String phatAm, String viDu, String maChuDe) {
        this.maTu = maTu;
        this.tu = tu;
        this.nghia = nghia;
        this.phatAm = phatAm;
        this.viDu = viDu;
        this.maChuDe = maChuDe;
    }

    public String getMaTu() {
        return maTu;
    }

    public void setMaTu(String maTu) {
        this.maTu = maTu;
    }

    public String getTu() {
        return tu;
    }

    public void setTu(String tu) {
        this.tu = tu;
    }

    public String getNghia() {
        return nghia;
    }

    public void setNghia(String nghia) {
        this.nghia = nghia;
    }

    public String getPhatAm() {
        return phatAm;
    }

    public void setPhatAm(String phatAm) {
        this.phatAm = phatAm;
    }

    public String getViDu() {
        return viDu;
    }

    public void setViDu(String viDu) {
        this.viDu = viDu;
    }

    public String getMaChuDe() {
        return maChuDe;
    }

    public void setMaChuDe(String maChuDe) {
        this.maChuDe = maChuDe;
    }
}
