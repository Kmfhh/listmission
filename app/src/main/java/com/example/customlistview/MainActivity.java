package com.example.customlistview;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.Toast;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    public static final int REQ_ADD = 1;
    public static final int REQ_EDIT = 2;

    private ListView listView;
    private ImageView imageView;
    private ArrayList<Toy> toyList;
    private ToyAdapter adapter;
    private int selectedPosition = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnAdd = findViewById(R.id.btnAdd);
        Button btnEdit = findViewById(R.id.btnEdit);
        listView = findViewById(R.id.listView);
        imageView = findViewById(R.id.imgPreview);

        // Initialize toy list with sample data
        toyList = new ArrayList<>();
        int[] imgs = new int[]{
                android.R.drawable.ic_menu_camera,
                android.R.drawable.ic_menu_gallery,
                android.R.drawable.ic_menu_report_image
        };
        toyList.add(new Toy(imgs[0], "Banana", "Yellow fruit", "$5"));
        toyList.add(new Toy(imgs[1], "Citrus", "Sour fruit", "$3"));
        toyList.add(new Toy(imgs[2], "Grape", "Small fruit", "$4"));

        adapter = new ToyAdapter(this, toyList);
        listView.setAdapter(adapter);

        // Handle item click
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                selectedPosition = position;
                Toy t = toyList.get(position);
                imageView.setImageResource(t.getImageRes());
                Toast.makeText(MainActivity.this, "Clicked: " + t.getTitle(), Toast.LENGTH_SHORT).show();
            }
        });

        // Handle item long-click (delete)
        listView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                toyList.remove(position);
                adapter.notifyDataSetChanged();
                if (position == selectedPosition) {
                    selectedPosition = -1;
                    imageView.setImageDrawable(null);
                }
                Toast.makeText(MainActivity.this, "Item deleted", Toast.LENGTH_SHORT).show();
                return true;
            }
        });

        // Add button
        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MainActivity.this, EditActivity.class);
                startActivityForResult(i, REQ_ADD);
            }
        });

        // Edit button
        btnEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (selectedPosition >= 0) {
                    Toy t = toyList.get(selectedPosition);
                    Intent i = new Intent(MainActivity.this, EditActivity.class);
                    i.putExtra("pos", selectedPosition);
                    i.putExtra("imageRes", t.getImageRes());
                    i.putExtra("title", t.getTitle());
                    i.putExtra("subtitle", t.getSubtitle());
                    i.putExtra("price", t.getPrice());
                    startActivityForResult(i, REQ_EDIT);
                } else {
                    Toast.makeText(MainActivity.this, "Select an item first", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode == RESULT_OK && data != null) {
            int img = data.getIntExtra("imageRes", android.R.drawable.ic_menu_report_image);
            String title = data.getStringExtra("title");
            String subtitle = data.getStringExtra("subtitle");
            String price = data.getStringExtra("price");

            if (requestCode == REQ_ADD) {
                toyList.add(new Toy(img, title, subtitle, price));
                adapter.notifyDataSetChanged();
            } else if (requestCode == REQ_EDIT) {
                int pos = data.getIntExtra("pos", -1);
                if (pos >= 0 && pos < toyList.size()) {
                    Toy t = toyList.get(pos);
                    t.setImageRes(img);
                    t.setTitle(title);
                    t.setSubtitle(subtitle);
                    t.setPrice(price);
                    adapter.notifyDataSetChanged();
                    if (pos == selectedPosition) {
                        imageView.setImageResource(img);
                    }
                }
            }
        }
    }


}
