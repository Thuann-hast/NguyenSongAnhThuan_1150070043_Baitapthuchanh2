package com.example.lab_2;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class VocabActivity extends AppCompatActivity {

    // Mảng icon các chủ đề từ vựng
    private static final int[] ID_DRAWABLES = {
            R.drawable.ic_baseline_language_24,      // Essentials
            R.drawable.ic_baseline_airplanemode_active_24, // Traveling
            R.drawable.ic_baseline_local_hospital_24, // Hospital
            R.drawable.ic_baseline_hotel_24,         // Hotel
            R.drawable.ic_baseline_restaurant_24,    // Restaurant
            R.drawable.ic_baseline_local_bar_24,     // Bar
            R.drawable.ic_baseline_store_24,         // Store
            R.drawable.ic_baseline_work_24,          // Work
            R.drawable.ic_baseline_access_time_24,   // Time
            R.drawable.ic_baseline_school_24,        // Education
            R.drawable.ic_baseline_movie_24          // Entertainment
    };

    // Mảng text cho các chủ đề
    private static final int[] ID_TEXTS = {
            R.string.txt_mess,
            R.string.txt_flight,
            R.string.txt_hospital,
            R.string.txt_hotel,
            R.string.txt_restaurant,
            R.string.txt_coctail,
            R.string.txt_store,
            R.string.txt_work,
            R.string.txt_time,
            R.string.txt_education,
            R.string.txt_movie
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vocab);

        // Khởi tạo danh sách chủ đề
        initView();
    }

    private void initView() {
        LinearLayout lnMain = findViewById(R.id.ln_main);
        lnMain.removeAllViews();

        // Duyệt qua từng chủ đề và thêm vào giao diện
        LayoutInflater inflater = LayoutInflater.from(this);

        for (int i = 0; i < ID_DRAWABLES.length; i++) {
            // Tạo item từ layout
            View itemView = inflater.inflate(R.layout.item_topic_vocab, lnMain, false);

            // Ánh xạ view
            ImageView ivTopic = itemView.findViewById(R.id.iv_vocab_topic);
            TextView tvTopic = itemView.findViewById(R.id.tv_vocab_topic);

            // Gán dữ liệu
            ivTopic.setImageResource(ID_DRAWABLES[i]);
            tvTopic.setText(ID_TEXTS[i]);

            // Thêm item vào LinearLayout chính
            lnMain.addView(itemView);
        }
    }
}
