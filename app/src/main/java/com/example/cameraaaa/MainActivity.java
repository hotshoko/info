package com.example.cameraaaa;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText nameet, adet;
    private String name, address, gender;
    private int age;
    private Spinner spinner;
    private RadioButton malerb;
    private Button cambtn, gobtn;
    private Bitmap bitmap;




    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        nameet = findViewById(R.id.nameet);
        adet = findViewById(R.id.adet);
        spinner = findViewById(R.id.spinner);
        malerb = findViewById(R.id.malerb);
        cambtn = findViewById(R.id.cambtn);
        gobtn = findViewById(R.id.gobtn);

        Integer [] ages = new Integer[100];
        for (int i = 0; i < 100; i++) {
            ages[i] = i + 1;
        }

        ArrayAdapter<Integer> adapter =
                new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, ages);

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                age = position + 1;
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        cambtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent cam=new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                startActivityForResult(cam,10);
            }
        });

        void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
            super.onActivityResult(requestCode, resultCode, data);
            if(requestCode==10)
                if(resultCode==RESULT_OK){
                    bitmap=(Bitmap) data.getExtras().get("data");
                }
        }

        Intent infoAc=new Intent(this,info.class);
        gobtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                name=nameet.getText().toString();
                address=adet.getText().toString();
                if(malerb.isChecked())
                    gender="male";
                else
                    gender="female";
                infoAc.putExtra("name",name);
                infoAc.putExtra("address",address);
                infoAc.putExtra("AGE",age);
                infoAc.putExtra("gender",gender);
                infoAc.putExtra("BITMAP",bitmap);
                startActivity(infoAc);


            }
        });

    }
}