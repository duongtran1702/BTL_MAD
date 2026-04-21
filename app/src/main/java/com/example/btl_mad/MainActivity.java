package com.example.btl_mad;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Ánh xạ Button
        Button btnQuanLyChuDe = findViewById(R.id.btnQuanLyChuDe);
        Button btnQuanLyTuVung = findViewById(R.id.btnQuanLyTuVung);
        Button btnBaoCaoTruyVan = findViewById(R.id.btnBaoCaoTruyVan);

        // Sự kiện click chuyển trang
        btnQuanLyChuDe.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, TopicActivity.class));
        });

        btnQuanLyTuVung.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, VocabularyActivity.class));
        });

        btnBaoCaoTruyVan.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, ReportActivity.class));
        });
    }
}