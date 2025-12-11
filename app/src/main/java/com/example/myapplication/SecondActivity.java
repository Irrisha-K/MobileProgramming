package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {//second activity to add new features in a device

    EditText marks;
    Button submit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.acitvity_second);

        marks = findViewById(R.id.marks);
        submit = findViewById(R.id.submitmarks);

        submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                // Get value from EditText
                String input = marks.getText().toString().trim();

                if (input.isEmpty()) {
                    marks.setError("Please enter marks");
                    return;
                }

                int value = Integer.parseInt(input);
                Intent i;

                if (value < 40) {
                    i = new Intent(SecondActivity.this, FailActivity.class);
//                    i.putExtra("status", "Fail");
//                    startActivity(i);

                } else if (value < 80) {
                    i = new Intent(SecondActivity.this, FirstActivity.class);
//                    i.putExtra("status", "Pass");
//                    startActivity(i);

                } else {
                    i = new Intent(SecondActivity.this, DistinctionActivity.class);
//                    i.putExtra("status", "Distinction");
//                    startActivity(i);
                }
                i.putExtra("status", value);
                startActivity(i);
            }



            });

    }
}
