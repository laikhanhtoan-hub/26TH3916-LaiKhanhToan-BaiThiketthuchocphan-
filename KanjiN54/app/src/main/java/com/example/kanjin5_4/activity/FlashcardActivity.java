package com.example.kanjin5_4.activity;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.kanjin5_4.R;

import android.graphics.Color;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;

import com.example.kanjin5_4.database.DatabaseHelper;
import com.example.kanjin5_4.model.Kanji;

import java.util.Collections;
import java.util.List;

public class FlashcardActivity extends AppCompatActivity {

    private Button btnFlashBack, btnShuffleCard;
    private Button btnDeckAll, btnDeckN5, btnDeckN4, btnDeckFav;
    private Button btnPrevCard, btnFlipCard, btnNextCard;
    private TextView tvCardProgress, tvCardSideBadge, tvFrontKanji;
    private TextView tvBackHanViet, tvBackMeaning, tvBackReading, tvBackExample;
    private LinearLayout layoutBackContent;
    private ConstraintLayout layoutCardBackground;
    private CardView cardFlashcard;

    private DatabaseHelper dbHelper;
    private List<Kanji> deckList;
    private int currentIndex = 0;
    private boolean isFront = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_flashcard);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        dbHelper = new DatabaseHelper(this);
        initViews();
        loadDeck("ALL", btnDeckAll);
        setupEvents();
    }
    private void initViews() {
        btnFlashBack = findViewById(R.id.btnFlashBack);
        btnShuffleCard = findViewById(R.id.btnShuffleCard);
        btnDeckAll = findViewById(R.id.btnDeckAll);
        btnDeckN5 = findViewById(R.id.btnDeckN5);
        btnDeckN4 = findViewById(R.id.btnDeckN4);
        btnDeckFav = findViewById(R.id.btnDeckFav);

        btnPrevCard = findViewById(R.id.btnPrevCard);
        btnFlipCard = findViewById(R.id.btnFlipCard);
        btnNextCard = findViewById(R.id.btnNextCard);

        tvCardProgress = findViewById(R.id.tvCardProgress);
        tvCardSideBadge = findViewById(R.id.tvCardSideBadge);
        tvFrontKanji = findViewById(R.id.tvFrontKanji);
        tvBackHanViet = findViewById(R.id.tvBackHanViet);
        tvBackMeaning = findViewById(R.id.tvBackMeaning);
        tvBackReading = findViewById(R.id.tvBackReading);
        tvBackExample = findViewById(R.id.tvBackExample);

        layoutBackContent = findViewById(R.id.layoutBackContent);
        layoutCardBackground = findViewById(R.id.layoutCardBackground);
        cardFlashcard = findViewById(R.id.cardFlashcard);
    }

    private void loadDeck(String filterType, Button selectedBtn) {
        // Đổi màu nút bộ thẻ đang chọn
        Button[] deckButtons = {btnDeckAll, btnDeckN5, btnDeckN4, btnDeckFav};
        for (Button btn : deckButtons) {
            btn.setBackgroundColor(Color.parseColor("#E0E0E0"));
            btn.setTextColor(Color.parseColor("#202124"));
        }
        selectedBtn.setBackgroundColor(Color.parseColor("#1A73E8"));
        selectedBtn.setTextColor(Color.parseColor("#FFFFFF"));

        deckList = dbHelper.getFilteredKanji("", filterType);
        currentIndex = 0;
        isFront = true;
        showCurrentCard();
    }

    private void showCurrentCard() {
        if (deckList == null || deckList.isEmpty()) {
            tvCardProgress.setText("Thẻ 0 / 0");
            tvCardSideBadge.setText("TRỐNG");
            tvFrontKanji.setVisibility(View.VISIBLE);
            tvFrontKanji.setText("∅");
            layoutBackContent.setVisibility(View.GONE);
            Toast.makeText(this, "Không có chữ Kanji nào trong mục này!", Toast.LENGTH_SHORT).show();
            return;
        }

        Kanji k = deckList.get(currentIndex);
        tvCardProgress.setText("Thẻ " + (currentIndex + 1) + " / " + deckList.size());

        // Gán dữ liệu cả 2 mặt
        tvFrontKanji.setText(k.getCharacter());
        tvBackHanViet.setText(k.getHanViet() + " (" + k.getCharacter() + ")");
        tvBackMeaning.setText(k.getMeaning());
        tvBackReading.setText("On: " + k.getOnyomi() + "\nKun: " + k.getKunyomi());
        tvBackExample.setText("VD: " + k.getExample());

        // Hiển thị đúng mặt đang mở
        if (isFront) {
            tvCardSideBadge.setText("MẶT TRƯỚC • " + k.getLevel());
            tvCardSideBadge.setBackgroundColor(Color.parseColor("#E8F0FE"));
            tvCardSideBadge.setTextColor(Color.parseColor("#1A73E8"));
            layoutCardBackground.setBackgroundColor(Color.parseColor("#FFFFFF"));

            tvFrontKanji.setVisibility(View.VISIBLE);
            layoutBackContent.setVisibility(View.GONE);
        } else {
            tvCardSideBadge.setText("MẶT SAU • " + k.getLevel());
            tvCardSideBadge.setBackgroundColor(Color.parseColor("#E6F4EA"));
            tvCardSideBadge.setTextColor(Color.parseColor("#137333"));
            layoutCardBackground.setBackgroundColor(Color.parseColor("#F1F8E9"));

            tvFrontKanji.setVisibility(View.GONE);
            layoutBackContent.setVisibility(View.VISIBLE);
        }
    }

    // Hiệu ứng lật thẻ mượt mà
    private void flipCardWithAnimation() {
        if (deckList == null || deckList.isEmpty()) return;

        cardFlashcard.animate()
                .rotationY(90f)
                .setDuration(150)
                .withEndAction(() -> {
                    isFront = !isFront;
                    showCurrentCard();
                    cardFlashcard.setRotationY(-90f);
                    cardFlashcard.animate()
                            .rotationY(0f)
                            .setDuration(150)
                            .start();
                })
                .start();
    }

    private void setupEvents() {
        btnFlashBack.setOnClickListener(v -> finish());

        btnDeckAll.setOnClickListener(v -> loadDeck("ALL", btnDeckAll));
        btnDeckN5.setOnClickListener(v -> loadDeck("N5", btnDeckN5));
        btnDeckN4.setOnClickListener(v -> loadDeck("N4", btnDeckN4));
        btnDeckFav.setOnClickListener(v -> loadDeck("FAVORITE", btnDeckFav));

        // Chạm vào thẻ hoặc bấm nút Lật thẻ đều xoay lật
        cardFlashcard.setOnClickListener(v -> flipCardWithAnimation());
        btnFlipCard.setOnClickListener(v -> flipCardWithAnimation());

        // Nút Trộn thẻ ngẫu nhiên
        btnShuffleCard.setOnClickListener(v -> {
            if (deckList != null && deckList.size() > 1) {
                Collections.shuffle(deckList);
                currentIndex = 0;
                isFront = true;
                showCurrentCard();
                Toast.makeText(this, "Đã xáo trộn ngẫu nhiên bộ thẻ!", Toast.LENGTH_SHORT).show();
            }
        });

        // Thẻ tiếp theo
        btnNextCard.setOnClickListener(v -> {
            if (deckList == null || deckList.isEmpty()) return;
            if (currentIndex < deckList.size() - 1) {
                currentIndex++;
            } else {
                currentIndex = 0; // Quay vòng về thẻ đầu
            }
            isFront = true;
            showCurrentCard();
        });

        // Thẻ trước đó
        btnPrevCard.setOnClickListener(v -> {
            if (deckList == null || deckList.isEmpty()) return;
            if (currentIndex > 0) {
                currentIndex--;
            } else {
                currentIndex = deckList.size() - 1; // Quay vòng về thẻ cuối
            }
            isFront = true;
            showCurrentCard();
        });
    }
}