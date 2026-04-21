package com.example.btl_mad.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.btl_mad.model.ChuDe;
import com.example.btl_mad.model.TuVung;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "HocTuVung.db";
    private static final int DATABASE_VERSION = 1;

    // Tên Schema: Bảng ChuDe
    public static final String TABLE_CHUDE = "ChuDe";
    public static final String COLUMN_MA_CD = "ma_chu_de";
    public static final String COLUMN_TEN_CD = "ten_chu_de";

    // Tên Schema: Bảng TuVung
    public static final String TABLE_TUVUNG = "TuVung";
    public static final String COLUMN_MA_TV = "ma_tu";
    public static final String COLUMN_TU = "tu";
    public static final String COLUMN_NGHIA = "nghia";
    public static final String COLUMN_PHAT_AM = "phat_am";
    public static final String COLUMN_VI_DU = "vi_du";
    public static final String COLUMN_FK_MA_CD = "ma_chu_de"; // Khóa ngoại

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Tạo bảng CHUDE
        String CREATE_CHUDE_TABLE = "CREATE TABLE " + TABLE_CHUDE + "("
                + COLUMN_MA_CD + " TEXT PRIMARY KEY,"
                + COLUMN_TEN_CD + " TEXT NOT NULL" + ")";
        db.execSQL(CREATE_CHUDE_TABLE);

        // Tạo bảng TUVUNG với foreign key
        String CREATE_TUVUNG_TABLE = "CREATE TABLE " + TABLE_TUVUNG + "("
                + COLUMN_MA_TV + " TEXT PRIMARY KEY,"
                + COLUMN_TU + " TEXT NOT NULL,"
                + COLUMN_NGHIA + " TEXT NOT NULL,"
                + COLUMN_PHAT_AM + " TEXT,"
                + COLUMN_VI_DU + " TEXT,"
                + COLUMN_FK_MA_CD + " TEXT,"
                + "FOREIGN KEY(" + COLUMN_FK_MA_CD + ") REFERENCES " + TABLE_CHUDE + "(" + COLUMN_MA_CD + ") ON DELETE SET NULL"
                + ")";
        db.execSQL(CREATE_TUVUNG_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TUVUNG);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CHUDE);
        onCreate(db);
    }

    // ================= YÊU CẦU: THÊM SỬA XÓA CHỦ ĐỀ =================

    public boolean addChuDe(ChuDe chuDe) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_MA_CD, chuDe.getMaChuDe());
        values.put(COLUMN_TEN_CD, chuDe.getTenChuDe());
        long result = db.insert(TABLE_CHUDE, null, values);
        db.close();
        return result != -1;
    }

    public List<ChuDe> getAllChuDe() {
        List<ChuDe> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_CHUDE, null);
        if (cursor.moveToFirst()) {
            do {
                list.add(new ChuDe(cursor.getString(0), cursor.getString(1)));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }

    public boolean updateChuDe(ChuDe chuDe) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_TEN_CD, chuDe.getTenChuDe());
        int result = db.update(TABLE_CHUDE, values, COLUMN_MA_CD + " = ?", new String[]{chuDe.getMaChuDe()});
        db.close();
        return result > 0;
    }

    public boolean deleteChuDe(String maChuDe) {
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete(TABLE_CHUDE, COLUMN_MA_CD + " = ?", new String[]{maChuDe});
        db.close();
        return result > 0;
    }

    // ================= YÊU CẦU: THÊM SỬA XÓA TỪ VỰNG =================

    public boolean addTuVung(TuVung tuVung) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_MA_TV, tuVung.getMaTu());
        values.put(COLUMN_TU, tuVung.getTu());
        values.put(COLUMN_NGHIA, tuVung.getNghia());
        values.put(COLUMN_PHAT_AM, tuVung.getPhatAm());
        values.put(COLUMN_VI_DU, tuVung.getViDu());
        values.put(COLUMN_FK_MA_CD, tuVung.getMaChuDe()); // Gán từ vào chủ đề (Khoá ngoại)
        long result = db.insert(TABLE_TUVUNG, null, values);
        db.close();
        return result != -1;
    }

    public boolean updateTuVung(TuVung tuVung) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_TU, tuVung.getTu());
        values.put(COLUMN_NGHIA, tuVung.getNghia());
        values.put(COLUMN_PHAT_AM, tuVung.getPhatAm());
        values.put(COLUMN_VI_DU, tuVung.getViDu());
        values.put(COLUMN_FK_MA_CD, tuVung.getMaChuDe());
        int result = db.update(TABLE_TUVUNG, values, COLUMN_MA_TV + " = ?", new String[]{tuVung.getMaTu()});
        db.close();
        return result > 0;
    }

    public boolean deleteTuVung(String maTu) {
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete(TABLE_TUVUNG, COLUMN_MA_TV + " = ?", new String[]{maTu});
        db.close();
        return result > 0;
    }

    // ================= YÊU CẦU BÁO CÁO - TRUY VẤN =================

    // 1. Liệt kê từ vựng theo chủ đề (Lấy toàn bộ thì chỉ cần join hoặc không cần tham số maCD)
    // Hoặc lấy tất cả từ vựng để hiển thị ở trang Quản lý Từ vựng
    public List<TuVung> getAllTuVung() {
        List<TuVung> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_TUVUNG, null);
        if (cursor.moveToFirst()) {
            do {
                list.add(new TuVung(cursor.getString(0), cursor.getString(1), cursor.getString(2),
                        cursor.getString(3), cursor.getString(4), cursor.getString(5)));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }

    // BÁO CÁO 1: Liệt kê theo chủ đề
    public List<TuVung> getTuVungTheoChuDe(String maChuDe) {
        List<TuVung> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_TUVUNG + " WHERE " + COLUMN_FK_MA_CD + " = ?", new String[]{maChuDe});
        if (cursor.moveToFirst()) {
            do {
                list.add(new TuVung(cursor.getString(0), cursor.getString(1), cursor.getString(2),
                        cursor.getString(3), cursor.getString(4), cursor.getString(5)));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }

    // BÁO CÁO 2: Tìm từ bắt đầu bằng 'ph' (ở phần phát âm) - Lọc chéo cùng Chủ Đề nếu có
    public List<TuVung> timTuVungBatDauPh(String maChuDe) {
        List<TuVung> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor;
        
        if (maChuDe == null || maChuDe.equals("ALL")) {
            cursor = db.rawQuery("SELECT * FROM " + TABLE_TUVUNG + " WHERE " + COLUMN_PHAT_AM + " LIKE ?", new String[]{"ph%"});
        } else {
            cursor = db.rawQuery("SELECT * FROM " + TABLE_TUVUNG + " WHERE " + COLUMN_PHAT_AM + " LIKE ? AND " + COLUMN_FK_MA_CD + " = ?", new String[]{"ph%", maChuDe});
        }
        
        if (cursor.moveToFirst()) {
            do {
                list.add(new TuVung(cursor.getString(0), cursor.getString(1), cursor.getString(2),
                        cursor.getString(3), cursor.getString(4), cursor.getString(5)));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }
}
