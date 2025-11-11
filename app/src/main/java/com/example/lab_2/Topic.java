package com.example.lab_2;

public class Topic {
    private String name;
    private int imageRes;

    public Topic(String name, int imageRes) {
        this.name = name;
        this.imageRes = imageRes;
    }

    public String getName() {
        return name;
    }

    public int getImageRes() {
        return imageRes;
    }
}
