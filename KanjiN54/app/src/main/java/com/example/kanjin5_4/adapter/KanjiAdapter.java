package com.example.kanjin5_4.adapter;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.kanjin5_4.R;
import com.example.kanjin5_4.database.DatabaseHelper;
import com.example.kanjin5_4.model.Kanji;

import java.util.List;

public class KanjiAdapter extends RecyclerView.Adapter<KanjiAdapter.KanjiViewHolder> {

    private Context context;
    private List<Kanji> kanjiList;
    private DatabaseHelper dbHelper;
    private OnKanjiClickListener listener;

    public interface OnKanjiClickListener {
        void onItemClick(Kanji kanji);
    }

    public KanjiAdapter(Context context, List<Kanji> kanjiList, DatabaseHelper dbHelper, OnKanjiClickListener listener) {
        this.context = context;
        this.kanjiList = kanjiList;
        this.dbHelper = dbHelper;
        this.listener = listener;
    }

    public void updateData(List<Kanji> newList) {
        this.kanjiList = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public KanjiViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_kanji, parent, false);
        return new KanjiViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull KanjiViewHolder holder, int position) {
        Kanji kanji = kanjiList.get(position);

        holder.tvCharacter.setText(kanji.getCharacter());
        holder.tvHanViet.setText(kanji.getHanViet());
        holder.tvMeaning.setText(kanji.getMeaning());
        holder.tvReading.setText("On: " + kanji.getOnyomi() + "  |  Kun: " + kanji.getKunyomi());
        holder.tvLevel.setText(kanji.getLevel());

        // Đổi màu badge N5 / N4 cho sinh động
        if ("N5".equals(kanji.getLevel())) {
            holder.tvLevel.setBackgroundColor(Color.parseColor("#E6F4EA"));
            holder.tvLevel.setTextColor(Color.parseColor("#137333"));
        } else {
            holder.tvLevel.setBackgroundColor(Color.parseColor("#FEF7E0"));
            holder.tvLevel.setTextColor(Color.parseColor("#B06000"));
        }

        // Hiển thị trạng thái ngôi sao
        if (kanji.getIsFavorite() == 1) {
            holder.btnFavorite.setImageResource(R.drawable.ic_star_filled);
        } else {
            holder.btnFavorite.setImageResource(R.drawable.ic_star_border);
        }

        // Bấm ngôi sao để bật/tắt yêu thích trực tiếp
        holder.btnFavorite.setOnClickListener(v -> {
            int newStatus = (kanji.getIsFavorite() == 1) ? 0 : 1;
            kanji.setIsFavorite(newStatus);
            dbHelper.updateFavoriteStatus(kanji.getId(), newStatus);
            notifyItemChanged(holder.getAdapterPosition());
        });

        // Bấm vào dòng để mở màn hình Chi tiết
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(kanji);
            }
        });
    }

    @Override
    public int getItemCount() {
        return kanjiList != null ? kanjiList.size() : 0;
    }

    public static class KanjiViewHolder extends RecyclerView.ViewHolder {
        TextView tvCharacter, tvHanViet, tvMeaning, tvReading, tvLevel;
        ImageButton btnFavorite;

        public KanjiViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCharacter = itemView.findViewById(R.id.tvItemCharacter);
            tvHanViet = itemView.findViewById(R.id.tvItemHanViet);
            tvMeaning = itemView.findViewById(R.id.tvItemMeaning);
            tvReading = itemView.findViewById(R.id.tvItemReading);
            tvLevel = itemView.findViewById(R.id.tvItemLevel);
            btnFavorite = itemView.findViewById(R.id.btnItemFavorite);
        }
    }
}