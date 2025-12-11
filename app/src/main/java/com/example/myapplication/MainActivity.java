package com.example.myapplication;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.BreakIterator;

public class MainActivity extends AppCompatActivity{

//    TextView result;
//    Button add, sub;
//    public int count;
//
//    void updateCount(int count){
//        result.setText(String.valueOf(count));
//        if (count<0){
//            result.setTextColor(Color.RED);
//        }else if(count>0){
//            result.setTextColor(Color.BLUE);
//        }
//        else{
//            result.setTextColor(Color.BLACK);
//        }
//    }

    protected void onCreate(Bundle savedInstanceState){

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_linear);


        getSupportFragmentManager().beginTransaction().replace(R.id.fragmentContainer,new MessageFragment()).commit();



//        Intent intent = getIntent();
//        String username = intent.getStringExtra("username");
//        int age = intent.getIntExtra("age", 0);
//

//        add = findViewById(R.id.btnadd);
//        sub = findViewById(R.id.btnsub);
//        result = findViewById(R.id.result);
//
//        add.setOnClickListener( v ->updateCount(++count));
//        sub.setOnClickListener( v ->updateCount(--count));

    }

    public void openSecondActivity(View view){//main acti bata second ma jana lai logic lekhna banako
        Intent intent = new Intent(this, SecondActivity.class);
        intent.putExtra("username","abc");
        intent.putExtra("age", 13);
        startActivity(intent);
    }




    //declare the variable
//    TextView texts;
//
//    Button red, gray, blue;

//    @Override
//    protected void onCreate(Bundle savedInstanceState){
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_linear);
//
//        //assigning the variables
//        texts = findViewById(R.id.texts);
//        red = findViewById(R.id.btnRed);
//        gray = findViewById(R.id.btnGray);
//        blue = findViewById(R.id.btnBlue);
//
//        red.setOnClickListener(v -> texts.setBackgroundColor(Color.RED));
//        gray.setOnClickListener(v -> texts.setBackgroundColor(Color.GRAY));
//        blue.setOnClickListener(v -> texts.setBackgroundColor(Color.BLUE));
//
//
//    }


//    @Override
//    protected void onCreate(Bundle savedInstanceState){
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_linear);
//
//        ListView listView = findViewById(R.id.listViewExample);
//
//        ArrayAdapter<CharSequence> listAdapter =ArrayAdapter.createFromResource(
//                this,
//                R.array.cake_list,
//                android.R.layout.simple_list_item_1
//        );
//
//        listView.setAdapter(listAdapter);
//
//        listView.setOnItemClickListener((parent,view,position,id) -> {
//            String selected  = parent.getItemAtPosition(position).toString();
//            Toast.makeText(this, "you selected: " + selected, Toast.LENGTH_SHORT).show();
//        });
//    }

}
