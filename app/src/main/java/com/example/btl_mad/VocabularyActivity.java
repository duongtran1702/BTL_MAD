package com.example.btl_mad;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.btl_mad.database.DatabaseHelper;
import com.example.btl_mad.model.ChuDe;
import com.example.btl_mad.model.TuVung;

import java.util.ArrayList;
import java.util.List;

public class VocabularyActivity extends AppCompatActivity {

    Spinner spinChuDe;
    EditText edtMaTu, edtTu, edtNghia, edtPhatAm, edtViDu;
    Button btnThem, btnSua, btnXoa;
    ListView lvTuVung;
    
    DatabaseHelper db;
    List<TuVung> listTuVung;
    List<ChuDe> listChuDe;
    
    // Custom Adapter hoặc ArrayAdapter đều được. 
    // Dùng List String hiển thị cho đơn giản và thân thiện với học sinh
    ArrayAdapter<String> adapterTuVung;
    List<String> displayList;
    
    ArrayAdapter<ChuDe> adapterChuDe;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vocabulary);

        // Ánh xạ
        spinChuDe = findViewById(R.id.spinChuDe);
        edtMaTu = findViewById(R.id.edtMaTu);
        edtTu = findViewById(R.id.edtTu);
        edtNghia = findViewById(R.id.edtNghia);
        edtPhatAm = findViewById(R.id.edtPhatAm);
        edtViDu = findViewById(R.id.edtViDu);
        
        btnThem = findViewById(R.id.btnThemTV);
        btnSua = findViewById(R.id.btnSuaTV);
        btnXoa = findViewById(R.id.btnXoaTV);
        lvTuVung = findViewById(R.id.lvTuVung);

        db = new DatabaseHelper(this);
        
        // Load Spinner ChuDe
        loadSpinner();
        
        // Load ListView
        loadData();

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        btnThem.setOnClickListener(v -> {
            TuVung tv = getTuVungFromForm();
            if (tv == null) return;
            
            if (db.addTuVung(tv)) {
                Toast.makeText(this, "Thêm thành công!", Toast.LENGTH_SHORT).show();
                loadData();
                clearInput();
            } else {
                Toast.makeText(this, "Mã từ đã tồn tại!", Toast.LENGTH_SHORT).show();
            }
        });

        btnSua.setOnClickListener(v -> {
            TuVung tv = getTuVungFromForm();
            if (tv == null) return;

            if (db.updateTuVung(tv)) {
                Toast.makeText(this, "Sửa thành công!", Toast.LENGTH_SHORT).show();
                loadData();
                clearInput();
            } else {
                Toast.makeText(this, "Lỗi khi sửa!", Toast.LENGTH_SHORT).show();
            }
        });

        btnXoa.setOnClickListener(v -> {
            String ma = edtMaTu.getText().toString();
            if (db.deleteTuVung(ma)) {
                Toast.makeText(this, "Xoá thành công!", Toast.LENGTH_SHORT).show();
                loadData();
                clearInput();
            } else {
                Toast.makeText(this, "Lỗi xoá!", Toast.LENGTH_SHORT).show();
            }
        });

        // Đổ dữ liệu ngược lại form khi click
        lvTuVung.setOnItemClickListener((parent, view, position, id) -> {
            TuVung selected = listTuVung.get(position);
            edtMaTu.setText(selected.getMaTu());
            edtTu.setText(selected.getTu());
            edtNghia.setText(selected.getNghia());
            edtPhatAm.setText(selected.getPhatAm());
            edtViDu.setText(selected.getViDu());
            
            edtMaTu.setEnabled(false); // Không sửa mã
            
            // Set spinner đúng vị trí chủ đề
            for (int i = 0; i < listChuDe.size(); i++) {
                if (listChuDe.get(i).getMaChuDe().equals(selected.getMaChuDe())) {
                    spinChuDe.setSelection(i);
                    break;
                }
            }
        });
    }

    private void loadSpinner() {
        listChuDe = db.getAllChuDe();
        adapterChuDe = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, listChuDe);
        spinChuDe.setAdapter(adapterChuDe);
    }

    private void loadData() {
        listTuVung = db.getAllTuVung();
        displayList = new ArrayList<>();
        for (TuVung tv : listTuVung) {
            displayList.add(tv.getTu() + " - " + tv.getNghia());
        }
        adapterTuVung = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, displayList);
        lvTuVung.setAdapter(adapterTuVung);
    }
    
    private TuVung getTuVungFromForm() {
        if (listChuDe.isEmpty()) {
            Toast.makeText(this, "Vui lòng tạo Chủ Đề trước!", Toast.LENGTH_SHORT).show();
            return null;
        }
        
        String ma = edtMaTu.getText().toString();
        String tu = edtTu.getText().toString();
        String nghia = edtNghia.getText().toString();
        String phatAm = edtPhatAm.getText().toString();
        String viDu = edtViDu.getText().toString();
        
        if (ma.isEmpty() || tu.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập Mã và Từ", Toast.LENGTH_SHORT).show();
            return null;
        }
        
        ChuDe selectedCD = (ChuDe) spinChuDe.getSelectedItem();
        
        return new TuVung(ma, tu, nghia, phatAm, viDu, selectedCD.getMaChuDe());
    }

    private void clearInput() {
        edtMaTu.setText("");
        edtTu.setText("");
        edtNghia.setText("");
        edtPhatAm.setText("");
        edtViDu.setText("");
        edtMaTu.setEnabled(true);
    }
}
