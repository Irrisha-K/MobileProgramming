package com.example.myapplication;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DistinctionActivity extends AppCompatActivity {

    TextView result;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fail);

        result = findViewById(R.id.resultText);

        int status = getIntent().getIntExtra("status", 0);
        result.setText("Result: " + status);
    }
}