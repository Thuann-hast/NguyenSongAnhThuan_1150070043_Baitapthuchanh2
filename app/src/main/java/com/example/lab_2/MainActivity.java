package com.example.lab_2;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

// ✅ Bổ sung các import còn thiếu
import com.example.lab_2.M000SplashFrg;
import com.example.lab_2.M001TopicFrg;
import com.example.lab_2.M002StoryFrg;
import com.example.lab_2.Topic;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Hiển thị màn hình Splash đầu tiên
        showFrg(new M000SplashFrg());
    }

    // Hàm hiển thị fragment lên layout chính
    private void showFrg(Fragment frg) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.ln_main, frg)
                .commit();
    }

    // Sau khi Splash kết thúc → sang màn hình danh sách chủ đề
    public void gotoM001Screen() {
        showFrg(new M001TopicFrg());
    }

    // Khi click vào chủ đề → sang danh sách truyện của chủ đề đó
    public void gotoM002Screen(Topic topic) {
        showFrg(M002StoryFrg.newInstance(topic));
    }
}
