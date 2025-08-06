package com.example.omanexplorer;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.GridView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class Home extends AppCompatActivity {
    Button logOutBtn;


    int[] images = {
            R.drawable.exp1,
            R.drawable.cont,
            R.drawable.aboutus101,
            R.drawable.payment,
            R.drawable.workhouer1,
    };

    String[] labels = {
            "Explore",
            "Contact Us",
            "About Us",
            "Payment",
            "Working hours",
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);


        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayShowTitleEnabled(true);
        getSupportActionBar().setTitle("Begin your journey with us today");


        GridView gridView = findViewById(R.id.gridView1);
        GridAdapter adapter = new GridAdapter(this, images, labels);
        gridView.setAdapter(adapter);


        gridView.setOnItemClickListener((parent, view, position, id) -> {
            if (position == 0) {
                Intent intent = new Intent(Home.this, Explore.class);
                startActivity(intent);

            } else if (position == 1) {
                Intent intent = new Intent(Home.this, ContactUs.class);
                startActivity(intent);

            } else if (position == 2) {
                Intent intent = new Intent(Home.this, AboutUs.class);
                startActivity(intent);

            } else if (position == 3) {
                Intent intent = new Intent(Home.this, Payment.class);
                startActivity(intent);

            }  else if (position == 4) {
                Intent intent = new Intent(Home.this, workinghouer.class);
                startActivity(intent);
            }

            Toast.makeText(this, "Clicked: " + labels[position], Toast.LENGTH_SHORT).show();
        });

        logOutBtn= findViewById(R.id.loginBtn);

        logOutBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(Home.this, MainActivity.class);
                startActivity(intent);
            }
        });
    }
}

