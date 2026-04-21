package com.example.btl_mad;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.btl_mad.database.DatabaseHelper;
import com.example.btl_mad.model.ChuDe;

import java.util.List;

public class TopicActivity extends AppCompatActivity {

    EditText edtMaCD, edtTenCD;
    Button btnThem, btnSua, btnXoa;
    ListView lvChuDe;
    DatabaseHelper db;
    List<ChuDe> listChuDe;
    ArrayAdapter<ChuDe> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_topic);

        // Ánh xạ
        edtMaCD = findViewById(R.id.edtMaCD);
        edtTenCD = findViewById(R.id.edtTenCD);
        btnThem = findViewById(R.id.btnThemCD);
        btnSua = findViewById(R.id.btnSuaCD);
        btnXoa = findViewById(R.id.btnXoaCD);
        lvChuDe = findViewById(R.id.lvChuDe);

        db = new DatabaseHelper(this);
        loadData();

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        // Xử lý Thêm
        btnThem.setOnClickListener(v -> {
            String ma = edtMaCD.getText().toString();
            String ten = edtTenCD.getText().toString();
            if (ma.isEmpty() || ten.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đủ thông tin", Toast.LENGTH_SHORT).show();
                return;
            }
            if (db.addChuDe(new ChuDe(ma, ten))) {
                Toast.makeText(this, "Thêm thành công!", Toast.LENGTH_SHORT).show();
                loadData();
                clearInput();
            } else {
                Toast.makeText(this, "Mã đã tồn tại hoặc lỗi!", Toast.LENGTH_SHORT).show();
            }
        });

        // Xử lý Sửa
        btnSua.setOnClickListener(v -> {
            String ma = edtMaCD.getText().toString();
            String ten = edtTenCD.getText().toString();
            if (db.updateChuDe(new ChuDe(ma, ten))) {
                Toast.makeText(this, "Sửa thành công!", Toast.LENGTH_SHORT).show();
                loadData();
                clearInput();
            } else {
                Toast.makeText(this, "Lỗi sửa thông tin!", Toast.LENGTH_SHORT).show();
            }
        });

        // Xử lý Xoá
        btnXoa.setOnClickListener(v -> {
            String ma = edtMaCD.getText().toString();
            if (db.deleteChuDe(ma)) {
                Toast.makeText(this, "Xoá thành công!", Toast.LENGTH_SHORT).show();
                loadData();
                clearInput();
            } else {
                Toast.makeText(this, "Lỗi khi xoá!", Toast.LENGTH_SHORT).show();
            }
        });

        // Click vào List để hiện lên EditText
        lvChuDe.setOnItemClickListener((parent, view, position, id) -> {
            ChuDe selected = listChuDe.get(position);
            edtMaCD.setText(selected.getMaChuDe());
            edtTenCD.setText(selected.getTenChuDe());
            // Mã chủ đề là khoá chính nên khi sửa không nên cho đổi mã
            edtMaCD.setEnabled(false);
        });
        
        // Nhấn nút Reset (có thể tự thêm nút hoặc mẹo click đúp màn hình - Ở đây cho đơn giản nhấn nút Xoá trắng ở dưới bằng cách tạo hàm clear)
    }

    private void loadData() {
        listChuDe = db.getAllChuDe();
        // Dùng ArrayAdapter mặc định cho nhanh, vì Model ChuDe đã override toString()
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listChuDe);
        lvChuDe.setAdapter(adapter);
    }

    private void clearInput() {
        edtMaCD.setText("");
        edtTenCD.setText("");
        edtMaCD.setEnabled(true);
    }
}
