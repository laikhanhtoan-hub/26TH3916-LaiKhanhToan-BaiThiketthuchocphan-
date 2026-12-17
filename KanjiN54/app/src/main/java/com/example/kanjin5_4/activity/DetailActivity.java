package com.example.kanjin5_4.activity;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.kanjin5_4.R;

import android.content.Intent;
import android.speech.tts.TextToSpeech;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;

import com.example.kanjin5_4.database.DatabaseHelper;
import com.example.kanjin5_4.model.Kanji;

import java.util.Locale;

public class DetailActivity extends AppCompatActivity {

    private TextView tvDetailLevel, tvDetailCharacter, tvDetailHanViet, tvDetailMeaning;
    private TextView tvDetailOnyomi, tvDetailKunyomi, tvDetailStroke, tvDetailExample;
    private Button btnDetailBack, btnSpeakExample, btnEditKanji, btnDeleteKanji;

    private Kanji currentKanji;
    private DatabaseHelper dbHelper;
    private TextToSpeech textToSpeech;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_detail);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        dbHelper = new DatabaseHelper(this);
        initViews();

        // Nhận đối tượng Kanji từ MainActivity gửi sang
        currentKanji = (Kanji) getIntent().getSerializableExtra("KANJI_DATA");
        if (currentKanji != null) {
            displayKanjiInfo(currentKanji);
        }

        // Khởi tạo bộ đọc giọng nói tiếng Nhật (TextToSpeech)
        textToSpeech = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) {
                textToSpeech.setLanguage(Locale.JAPANESE);
            }
        });

        setupEvents();
    }

    private void initViews() {
        tvDetailLevel = findViewById(R.id.tvDetailLevel);
        tvDetailCharacter = findViewById(R.id.tvDetailCharacter);
        tvDetailHanViet = findViewById(R.id.tvDetailHanViet);
        tvDetailMeaning = findViewById(R.id.tvDetailMeaning);
        tvDetailOnyomi = findViewById(R.id.tvDetailOnyomi);
        tvDetailKunyomi = findViewById(R.id.tvDetailKunyomi);
        tvDetailStroke = findViewById(R.id.tvDetailStroke);
        tvDetailExample = findViewById(R.id.tvDetailExample);

        btnDetailBack = findViewById(R.id.btnDetailBack);
        btnSpeakExample = findViewById(R.id.btnSpeakExample);
        btnEditKanji = findViewById(R.id.btnEditKanji);
        btnDeleteKanji = findViewById(R.id.btnDeleteKanji);
    }

    private void displayKanjiInfo(Kanji k) {
        tvDetailLevel.setText(k.getLevel());
        tvDetailCharacter.setText(k.getCharacter());
        tvDetailHanViet.setText(k.getHanViet());
        tvDetailMeaning.setText(k.getMeaning());
        tvDetailOnyomi.setText("• Âm Onyomi: " + k.getOnyomi());
        tvDetailKunyomi.setText("• Âm Kunyomi: " + k.getKunyomi());
        tvDetailStroke.setText("• Số nét viết: " + k.getStrokeCount() + " nét");
        tvDetailExample.setText(k.getExample());
    }

    private void setupEvents() {
        btnDetailBack.setOnClickListener(v -> finish());

        // Phát âm từ vựng tiếng Nhật
        btnSpeakExample.setOnClickListener(v -> {
            if (currentKanji != null && textToSpeech != null) {
                // Lấy phần tiếng Nhật trước dấu hai chấm (VD: "日本 (にほん)") để đọc chuẩn nhất
                String rawExample = currentKanji.getExample();
                String textToSpeak = rawExample.contains(":") ? rawExample.split(":")[0] : currentKanji.getCharacter();
                textToSpeech.speak(textToSpeak, TextToSpeech.QUEUE_FLUSH, null, null);
            }
        });

        // Mở màn hình Chỉnh sửa
        btnEditKanji.setOnClickListener(v -> {
            Intent intent = new Intent(DetailActivity.this, AddEditKanjiActivity.class);
            intent.putExtra("KANJI_EDIT", currentKanji);
            startActivity(intent);
            finish(); // Đóng màn hình chi tiết để sau khi sửa xong quay thẳng về MainActivity cập nhật mới
        });

        // Xác nhận Xóa bằng AlertDialog
        btnDeleteKanji.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Xác nhận xóa")
                    .setMessage("Bạn có chắc muốn xóa chữ Kanji \"" + currentKanji.getCharacter() + "\" khỏi từ điển?")
                    .setPositiveButton("Xóa", (dialog, which) -> {
                        dbHelper.deleteKanji(currentKanji.getId());
                        Toast.makeText(this, "Đã xóa thành công!", Toast.LENGTH_SHORT).show();
                        finish();
                    })
                    .setNegativeButton("Hủy", null)
                    .show();
        });
    }

    @Override
    protected void onDestroy() {
        if (textToSpeech != null) {
            textToSpeech.stop();
            textToSpeech.shutdown();
        }
        super.onDestroy();
    }


}