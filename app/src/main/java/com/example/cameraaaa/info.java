package com.example.cameraaaa;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class info extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_info);


        public class info extends AppCompatActivity {
            @SuppressLint("MissingInflatedId")
            @Override
            protected void onCreate(Bundle savedInstanceState) {
                super.onCreate(savedInstanceState);
                setContentView(R.layout.activity_info);
                ImageView avi =findViewById(R.id.avatar);
                TextView tv = findViewById(R.id.information);

                Intent infoextra = getIntent();
                String name = infoextra.getStringExtra("name");
                String address = infoextra.getStringExtra("address");
                String gender = infoextra.getStringExtra("gender");
                int age = infoextra.getIntExtra("AGE", 0);
                Bitmap bitmap = infoextra.getParcelableExtra("BITMAP");


                avi.setImageBitmap(bitmap);
                tv.setText("your name is "+name+" your address is "+address+" you are a "+gender+" you are "+age+" years old");

            }
        }
    }
}