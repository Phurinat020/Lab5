package com.example.lab5;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button aboutMeButton,addNoteButton,addCheckListButton;
    ImageView logo;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        aboutMeButton = findViewById(R.id.button);//event source
        logo = findViewById(R.id.imageView);
        logo.setImageResource(R.drawable.note);

        aboutMeButton.setOnClickListener(new View.OnClickListener() { //event listener
            @Override
            public void onClick(View view) { //event handler
                //do some thing
                System.out.println("Click");
                Intent aboutMeActivity = new Intent(getApplicationContext(),AboutMeActivity.class);
                startActivity(aboutMeActivity);
            }
        });

        addNoteButton = findViewById(R.id.button2);
        addNoteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                System.out.println("Add");
                Intent addNoteActivity = new Intent(getApplicationContext(),AddNoteActivity.class);
                startActivity(addNoteActivity);
            }
        });

        addCheckListButton = findViewById(R.id.button5);
        addCheckListButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                System.out.println("AddCheckList");
                Intent addCheckListActivity = new Intent(getApplicationContext(),AddCheckListActivity.class);
                startActivity(addCheckListActivity);
            }
        });
    }
}