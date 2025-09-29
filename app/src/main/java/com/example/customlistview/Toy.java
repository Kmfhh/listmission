package com.example.customlistview;


import java.io.Serializable;


public class Toy implements Serializable {
    private int imageRes;
    private String title;
    private String subtitle;
    private String price;


    public Toy(int imageRes, String title, String subtitle, String price) {
        this.imageRes = imageRes;
        this.title = title;
        this.subtitle = subtitle;
        this.price = price;
    }


    public int getImageRes() { return imageRes; }
    public void setImageRes(int imageRes) { this.imageRes = imageRes; }


    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }


    public String getSubtitle() { return subtitle; }
    public void setSubtitle(String subtitle) { this.subtitle = subtitle; }


    public String getPrice() { return price; }
    public void setPrice(String price) { this.price = price; }
}