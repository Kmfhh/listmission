package com.example.customlistview;


import androidx.appcompat.app.AppCompatActivity;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;


public class EditActivity extends AppCompatActivity {
    private ImageView ivProduct;
    private Button btnPic, btnSave, btnCancel;
    private EditText etTitle, etSubtitle, etPrice;
    private int[] sampleImgs = new int[]{android.R.drawable.ic_menu_camera, android.R.drawable.ic_menu_gallery, android.R.drawable.ic_menu_report_image};
    private int curImgIndex = 0;
    private int imageRes = android.R.drawable.ic_menu_report_image;
    private int pos = -1;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit);}}