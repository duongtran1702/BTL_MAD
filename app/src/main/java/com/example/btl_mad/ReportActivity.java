package com.example.btl_mad;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.btl_mad.database.DatabaseHelper;
import com.example.btl_mad.model.ChuDe;
import com.example.btl_mad.model.TuVung;

import java.util.ArrayList;
import java.util.List;

public class ReportActivity extends AppCompatActivity {

    Spinner spinLocChuDe;
    Button btnLocCD, btnTimPh;
    ListView lvKetQua;
    
    DatabaseHelper db;
    List<ChuDe> listChuDe;
    ArrayAdapter<ChuDe> adapterChuDe;
    ArrayAdapter<String> adapterKetQua;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report);

        spinLocChuDe = findViewById(R.id.spinLocChuDe);
        btnLocCD = findViewById(R.id.btnLocCD);
        btnTimPh = findViewById(R.id.btnTimPh);
        lvKetQua = findViewById(R.id.lvKetQua);

        db = new DatabaseHelper(this);
        loadSpinner();

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        // XL Yêu cầu 1: Lọc theo cđ
        btnLocCD.setOnClickListener(v -> {
            if (listChuDe.isEmpty()) return;
            ChuDe selectedCD = (ChuDe) spinLocChuDe.getSelectedItem();
            
            List<TuVung> result;
            if (selectedCD.getMaChuDe().equals("ALL")) {
                // Nếu User chọn "Tất cả Chủ Đề"
                result = db.getAllTuVung();
            } else {
                result = db.getTuVungTheoChuDe(selectedCD.getMaChuDe());
            }
            
            hienThiKetQua(result);
            if (result.isEmpty()) {
                Toast.makeText(this, "Không có từ vựng thuộc chủ đề này", Toast.LENGTH_SHORT).show();
            }
        });

        // XL Yêu cầu 2: Tìm phát âm "ph" kết hợp Chủ đề đang chọn ở trên
        btnTimPh.setOnClickListener(v -> {
            if (listChuDe.isEmpty()) return;
            ChuDe selectedCD = (ChuDe) spinLocChuDe.getSelectedItem();
            
            List<TuVung> result = db.timTuVungBatDauPh(selectedCD.getMaChuDe());
            hienThiKetQua(result);
            if (result.isEmpty()) {
                Toast.makeText(this, "Chủ đề này không có từ nào có phát âm bắt đầu bằng 'ph'", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void loadSpinner() {
        listChuDe = db.getAllChuDe();
        
        // Thêm mục "Tất cả Chủ Đề" vào đầu danh sách
        listChuDe.add(0, new ChuDe("ALL", "-- Tất cả Chủ Đề --"));
        
        adapterChuDe = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, listChuDe);
        spinLocChuDe.setAdapter(adapterChuDe);
    }

    // Hàm chuyển đổi Mã -> Tên Chủ đề để hiển thị cho đẹp
    private String getTenChuDeTuMa(String maCD) {
        for (ChuDe cd : listChuDe) {
            if (cd.getMaChuDe().equals(maCD)) {
                return cd.getTenChuDe();
            }
        }
        return maCD;
    }

    private void hienThiKetQua(List<TuVung> tvList) {
        List<String> listString = new ArrayList<>();
        for (TuVung tv : tvList) {
            String str = "Từ: " + tv.getTu() + "\n" +
                         "Nghĩa: " + tv.getNghia() + "\n" +
                         "Phát âm: " + (tv.getPhatAm() != null ? tv.getPhatAm() : "") + "\n" +
                         "Chủ đề: " + getTenChuDeTuMa(tv.getMaChuDe()); // Đã chuyển Mã thành Tên Chủ đề
            listString.add(str);
        }
        adapterKetQua = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listString);
        lvKetQua.setAdapter(adapterKetQua);
    }
}
