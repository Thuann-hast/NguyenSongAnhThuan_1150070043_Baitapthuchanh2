package com.example.lab_2;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class M002StoryFrg extends Fragment {
    private static final String KEY_TOPIC = "key_topic";
    private RecyclerView rcvStories;
    private ArrayList<Story> stories = new ArrayList<>();

    // ✅ Hàm tạo instance kèm dữ liệu chủ đề
    public static M002StoryFrg newInstance(Topic topic) {
        M002StoryFrg frg = new M002StoryFrg();
        Bundle args = new Bundle();
        args.putString(KEY_TOPIC, topic.getName());
        frg.setArguments(args);
        return frg;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.m002_frg_story, container, false);
        rcvStories = view.findViewById(R.id.rcvStories);
        initData();
        setupRecycler();
        return view;
    }

    // ✅ Tạo dữ liệu mẫu (tùy theo tên chủ đề)
    private void initData() {
        String topicName = getArguments() != null ? getArguments().getString(KEY_TOPIC) : "";

        if (topicName.equals("Con gái")) {
            stories.add(new Story("Vừa đúng vừa sai", "Một câu chuyện vui về con gái."));
            stories.add(new Story("Tình huống khó đỡ", "Một tình huống hài hước khác."));
        } else if (topicName.equals("Học hành")) {
            stories.add(new Story("Đi học muộn", "Chuyện cười về học sinh đi học trễ."));
        } else if (topicName.equals("Gia đình")) {
            stories.add(new Story("Gia đình nhỏ", "Một câu chuyện vui trong gia đình."));
        } else {
            stories.add(new Story("Truyện vui ngẫu nhiên", "Câu chuyện mặc định."));
        }
    }

    // ✅ Cài đặt RecyclerView
    private void setupRecycler() {
        StoryAdapter adapter = new StoryAdapter(stories);
        rcvStories.setLayoutManager(new LinearLayoutManager(getContext()));
        rcvStories.setAdapter(adapter);
    }
}
