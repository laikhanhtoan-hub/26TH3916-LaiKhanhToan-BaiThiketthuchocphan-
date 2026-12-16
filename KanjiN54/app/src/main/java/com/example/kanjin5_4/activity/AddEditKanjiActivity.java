package com.example.kanjin5_4.activity;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.kanjin5_4.R;

import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.example.kanjin5_4.database.DatabaseHelper;
import com.example.kanjin5_4.model.Kanji;


public class AddEditKanjiActivity extends AppCompatActivity {

    private TextView tvFormTitle;
    private EditText edtCharacter, edtHanViet, edtMeaning, edtOnyomi, edtKunyomi, edtStrokeCount, edtExample;
    private RadioGroup rgLevel;
    private RadioButton rbN5, rbN4;
    private Button btnCancelForm, btnSaveKanji;

    private DatabaseHelper dbHelper;
    private Kanji editingKanji = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_add_edit_kanji);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        dbHelper = new DatabaseHelper(this);
        initViews();

        // Kiểm tra xem có phải chế độ Chỉnh sửa không
        if (getIntent().hasExtra("KANJI_EDIT")) {
            editingKanji = (Kanji) getIntent().getSerializableExtra("KANJI_EDIT");
            if (editingKanji != null) {
                tvFormTitle.setText("Cập Nhật Chữ Kanji");
                fillExistingData(editingKanji);
            }
        }

        btnCancelForm.setOnClickListener(v -> finish());
        btnSaveKanji.setOnClickListener(v -> saveKanji());

    }

    private void initViews() {
        tvFormTitle = findViewById(R.id.tvFormTitle);
        edtCharacter = findViewById(R.id.edtCharacter);
        edtHanViet = findViewById(R.id.edtHanViet);
        edtMeaning = findViewById(R.id.edtMeaning);
        edtOnyomi = findViewById(R.id.edtOnyomi);
        edtKunyomi = findViewById(R.id.edtKunyomi);
        edtStrokeCount = findViewById(R.id.edtStrokeCount);
        edtExample = findViewById(R.id.edtExample);
        rgLevel = findViewById(R.id.rgLevel);
        rbN5 = findViewById(R.id.rbN5);
        rbN4 = findViewById(R.id.rbN4);
        btnCancelForm = findViewById(R.id.btnCancelForm);
        btnSaveKanji = findViewById(R.id.btnSaveKanji);
    }

    private void fillExistingData(Kanji k) {
        edtCharacter.setText(k.getCharacter());
        edtHanViet.setText(k.getHanViet());
        edtMeaning.setText(k.getMeaning());
        edtOnyomi.setText(k.getOnyomi());
        edtKunyomi.setText(k.getKunyomi());
        edtStrokeCount.setText(String.valueOf(k.getStrokeCount()));
        edtExample.setText(k.getExample());

        if ("N4".equals(k.getLevel())) {
            rbN4.setChecked(true);
        } else {
            rbN5.setChecked(true);
        }
    }

    private void saveKanji() {
        String character = edtCharacter.getText().toString().trim();
        String hanViet = edtHanViet.getText().toString().trim();
        String meaning = edtMeaning.getText().toString().trim();
        String onyomi = edtOnyomi.getText().toString().trim();
        String kunyomi = edtKunyomi.getText().toString().trim();
        String strokeStr = edtStrokeCount.getText().toString().trim();
        String example = edtExample.getText().toString().trim();

        // Kiểm tra dữ liệu bắt buộc
        if (character.isEmpty() || hanViet.isEmpty() || meaning.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đủ Chữ Kanji, Hán Việt và Nghĩa!", Toast.LENGTH_SHORT).show();
            return;
        }

        int strokes = strokeStr.isEmpty() ? 1 : Integer.parseInt(strokeStr);
        String level = rbN4.isChecked() ? "N4" : "N5";
        if (onyomi.isEmpty()) onyomi = "-";
        if (kunyomi.isEmpty()) kunyomi = "-";
        if (example.isEmpty()) example = character + ": " + meaning;

        if (editingKanji == null) {
            // Thêm mới
            Kanji newKanji = new Kanji(character, hanViet, onyomi, kunyomi, meaning, strokes, level, example, 0);
            dbHelper.insertKanji(newKanji);
            Toast.makeText(this, "Đã thêm chữ " + character + " thành công!", Toast.LENGTH_SHORT).show();
        } else {
            // Cập nhật
            editingKanji.setCharacter(character);
            editingKanji.setHanViet(hanViet);
            editingKanji.setMeaning(meaning);
            editingKanji.setOnyomi(onyomi);
            editingKanji.setKunyomi(kunyomi);
            editingKanji.setStrokeCount(strokes);
            editingKanji.setLevel(level);
            editingKanji.setExample(example);

            dbHelper.updateKanji(editingKanji);
            Toast.makeText(this, "Đã cập nhật chữ " + character + "!", Toast.LENGTH_SHORT).show();
        }
        finish();
    }

}