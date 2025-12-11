package com.example.myapplication;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ToggleButton extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState){

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_toggle);

        android.widget.ToggleButton toggleBtn = findViewById(R.id.toggleBtn);
        LinearLayout toggleScrollView = findViewById(R.id.lineartoggle);
        TextView toggleTextView = findViewById(R.id.texts);

        toggleBtn.setOnCheckedChangeListener((button, isChecked) -> {
            System.out.println("hi");
            if (isChecked){
                toggleScrollView.setBackgroundColor(Color.GRAY);
                toggleTextView.setTextColor(Color.WHITE);
                toggleBtn.setBackgroundColor(Color.BLACK);
                toggleBtn.setTextColor(Color.WHITE);
            }
            else {
                toggleScrollView.setBackgroundColor(Color.WHITE);
                toggleTextView.setTextColor(Color.BLACK);
                toggleBtn.setBackgroundColor(Color.WHITE);
                toggleBtn.setTextColor(Color.BLACK);
            }
        });

    }
}