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

public class M001TopicFrg extends Fragment {
    private RecyclerView rcvTopics;
    private ArrayList<Topic> topics;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.m001_frg_topic, container, false);
        rcvTopics = view.findViewById(R.id.rcvTopics);
        initData();
        setupRecycler();
        return view;
    }

    private void initData() {
        topics = new ArrayList<>();
        topics.add(new Topic("Con gái", R.drawable.ic_congai));
        topics.add(new Topic("Học hành", R.drawable.ic_launcher_foreground));
        topics.add(new Topic("Gia đình", R.drawable.ic_launcher_background));
    }

    private void setupRecycler() {
        TopicAdapter adapter = new TopicAdapter(topics, topic -> {
            ((MainActivity) getActivity()).gotoM002Screen(topic);
        });
        rcvTopics.setLayoutManager(new LinearLayoutManager(getContext()));
        rcvTopics.setAdapter(adapter);
    }
}
