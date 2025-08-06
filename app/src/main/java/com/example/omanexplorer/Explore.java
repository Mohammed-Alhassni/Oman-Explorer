package com.example.omanexplorer;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.GridView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.HashMap;
import java.util.Map;

public class Explore extends AppCompatActivity {

    private int[] images = {
            R.drawable.camping10,
            R.drawable.kayak10,
            R.drawable.hiking10,
            R.drawable.diving10,
            R.drawable.caving10,
            R.drawable.climbing10,
            R.drawable.par,
            R.drawable.sw,
    };

    private String[] labels = {
            "Camping",
            "Kayak",
            "Hiking",
            "Diving",
            "Caving",
            "Climbing",
            "Paragliding",
            "Swimming",
    };

    private Map<Integer, Class<?>> activityMap;

    private static final int CAMPING = 0;
    private static final int KAYAK = 1;
    private static final int HIKING = 2;
    private static final int DIVING = 3;
    private static final int CAVING = 4;
    private static final int CLIMBING = 5;
    private static final int Paragliding = 6;
    private static final int Swimming = 7;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_explore);

        initializeActivityMap();

        GridView gridView = findViewById(R.id.gridView1);
        GridAdapter adapter = new GridAdapter(this, images, labels);
        gridView.setAdapter(adapter);

        gridView.setOnItemClickListener((parent, view, position, id) -> {
            Class<?> activityClass = activityMap.get(position);
            if (activityClass != null) {
                Intent intent = new Intent(Explore.this, activityClass);
                startActivity(intent);

                Toast.makeText(Explore.this, "Clicked: " + labels[position], Toast.LENGTH_SHORT).show();
            }
        });

        Button backButton = findViewById(R.id.back_button);
        backButton.setOnClickListener(v -> {
            Intent intent = new Intent(Explore.this, Home.class);
            startActivity(intent);
            finish();
        });
    }

    private void initializeActivityMap() {
        activityMap = new HashMap<>();
        activityMap.put(CAMPING, Camping.class);
        activityMap.put(KAYAK, kayak.class);
        activityMap.put(HIKING, hiking.class);
        activityMap.put(DIVING, diving.class);
        activityMap.put(CAVING, caving.class);
        activityMap.put(CLIMBING, climbing.class);
        activityMap.put(Paragliding, Paragliding.class);
        activityMap.put(Swimming, Swimming.class);
    }
}
