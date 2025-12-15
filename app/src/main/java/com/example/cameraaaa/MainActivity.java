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
import android.widget.CalendarView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.cameraaaa.R;

import java.util.Calendar;

public class MainActivity extends AppCompatActivity {
    private EditText nameEt,addressEt;
    private String name,address;
    private int age;
    private RadioButton maleRB;
    private String gender;
    private Button cambtn,go;
    private Spinner ageSpinner;
    private Bitmap bitmap;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cambtn = findViewById(R.id.cambtn);
        go = findViewById(R.id.gobtn);
        nameEt = findViewById(R.id.nameET);
        addressEt = findViewById(R.id.addressET);
        maleRB = findViewById(R.id.maleRB);
        ageSpinner = findViewById(R.id.spinner);

        Integer[] ages = new Integer[100];
        for (int i = 0; i < 100; i++) {
            ages[i] = i + 1;
        }

        ArrayAdapter<Integer> adapter =
                new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, ages);

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        ageSpinner.setAdapter(adapter);

        // When age changes in Spinner
        ageSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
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
        Intent infoAc=new Intent(this, com.example.cameraaaa.info.class);
        go.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                name=nameEt.getText().toString();
                address=addressEt.getText().toString();
                if(maleRB.isChecked())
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

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if(requestCode==10)
            if(resultCode==RESULT_OK){
                bitmap=(Bitmap) data.getExtras().get("data");
            }
    }

    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        age = position + 1;
    }
}