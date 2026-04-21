package com.example.btl_mad.model;

public class ChuDe {
    private String maChuDe;
    private String tenChuDe;

    public ChuDe() {
    }

    public ChuDe(String maChuDe, String tenChuDe) {
        this.maChuDe = maChuDe;
        this.tenChuDe = tenChuDe;
    }

    public String getMaChuDe() {
        return maChuDe;
    }

    public void setMaChuDe(String maChuDe) {
        this.maChuDe = maChuDe;
    }

    public String getTenChuDe() {
        return tenChuDe;
    }

    public void setTenChuDe(String tenChuDe) {
        this.tenChuDe = tenChuDe;
    }

    // Hiển thị tên trên Spinner
    @Override
    public String toString() {
        return tenChuDe;
    }
}
