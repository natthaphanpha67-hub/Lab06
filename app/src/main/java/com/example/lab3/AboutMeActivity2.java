package com.example.lab3;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AboutMeActivity2 extends AppCompatActivity {

    Button backMain;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_about_me2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;

        });

        backMain = findViewById(R.id.button2);//event source//event listener
        backMain.setOnClickListener(new View.OnClickListener() { //event listener
            @Override
            public void onClick(View view) { //event handler
                //do some thing : change to "about me" page
                System.out.println("Clickkkkkk");
                Intent backToMain = new Intent(getApplicationContext(),MainActivity.class);
                startActivity(backToMain);
            }
        });
    }
}