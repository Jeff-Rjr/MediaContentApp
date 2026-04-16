package com.example.mediacontentapp.models;

public class NewsItem {

    public String title;
    public String description;
    public String category;   // E-sports, Basketball, News
    public String imageUrl;   // a placeholder for now since data is hard-coded temporarily
    public boolean isBookmarked;

    public NewsItem(String title, String description,
                    String category, String imageUrl) {
        this.title        = title;
        this.description  = description;
        this.category     = category;
        this.imageUrl     = imageUrl;
        this.isBookmarked = false;
    }
}