package com.example.kanjin5_4.activity;

import android.os.Bundle;

import android.graphics.Color;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import android.content.Intent;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.kanjin5_4.R;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.kanjin5_4.adapter.KanjiAdapter;
import com.example.kanjin5_4.database.DatabaseHelper;
import com.example.kanjin5_4.model.Kanji;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private EditText edtSearch;
    private Button btnFilterAll, btnFilterN5, btnFilterN4, btnFilterFav, btnOpenFlashcard;
    private TextView tvTotalCount;
    private RecyclerView rvKanji;
    private FloatingActionButton fabAddKanji;

    private DatabaseHelper dbHelper;
    private KanjiAdapter adapter;
    private String currentFilter = "ALL"; // ALL, N5, N4, FAVORITE

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initViews();
        dbHelper = new DatabaseHelper(this);

        // Thiết lập RecyclerView
        rvKanji.setLayoutManager(new LinearLayoutManager(this));
        List<Kanji> initialList = dbHelper.getFilteredKanji("", currentFilter);

        adapter = new KanjiAdapter(this, initialList, dbHelper, kanji -> {
            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
            intent.putExtra("KANJI_DATA", kanji);
            startActivity(intent);
        });

        rvKanji.setAdapter(adapter);
        updateTotalCount(initialList.size());

        setupEvents();
    }
    private void initViews() {
        edtSearch = findViewById(R.id.edtSearch);
        btnFilterAll = findViewById(R.id.btnFilterAll);
        btnFilterN5 = findViewById(R.id.btnFilterN5);
        btnFilterN4 = findViewById(R.id.btnFilterN4);
        btnFilterFav = findViewById(R.id.btnFilterFav);
        btnOpenFlashcard = findViewById(R.id.btnOpenFlashcard);
        tvTotalCount = findViewById(R.id.tvTotalCount);
        rvKanji = findViewById(R.id.rvKanji);
        fabAddKanji = findViewById(R.id.fabAddKanji);
    }

    private void setupEvents() {
        // Tìm kiếm theo thời gian thực khi gõ chữ
        edtSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                loadData();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        // Các nút lọc
        btnFilterAll.setOnClickListener(v -> selectFilter("ALL", btnFilterAll));
        btnFilterN5.setOnClickListener(v -> selectFilter("N5", btnFilterN5));
        btnFilterN4.setOnClickListener(v -> selectFilter("N4", btnFilterN4));
        btnFilterFav.setOnClickListener(v -> selectFilter("FAVORITE", btnFilterFav));

        // Tạm thông báo cho 2 nút sẽ làm ở Bước 3 & Bước 4
        fabAddKanji.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddEditKanjiActivity.class);
            startActivity(intent);
        });
        btnOpenFlashcard.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, FlashcardActivity.class);
            startActivity(intent);
        });
    }

    private void selectFilter(String filterType, Button selectedButton) {
        currentFilter = filterType;

        // Reset màu tất cả nút lọc
        Button[] buttons = {btnFilterAll, btnFilterN5, btnFilterN4, btnFilterFav};
        for (Button btn : buttons) {
            btn.setBackgroundColor(Color.parseColor("#E0E0E0"));
            btn.setTextColor(Color.parseColor("#202124"));
        }

        // Tô nổi bật nút đang chọn
        selectedButton.setBackgroundColor(Color.parseColor("#1A73E8"));
        selectedButton.setTextColor(Color.parseColor("#FFFFFF"));

        loadData();
    }

    private void loadData() {
        String keyword = edtSearch.getText().toString();
        List<Kanji> list = dbHelper.getFilteredKanji(keyword, currentFilter);
        adapter.updateData(list);
        updateTotalCount(list.size());
    }

    private void updateTotalCount(int count) {
        tvTotalCount.setText("Hiển thị: " + count + " chữ Kanji");
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }
}