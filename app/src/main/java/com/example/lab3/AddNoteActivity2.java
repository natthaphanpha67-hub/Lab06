package com.example.lab3;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Date;

public class AddNoteActivity2 extends AppCompatActivity {

    Button submitButton;
    EditText title,textContent;
    TextView display;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_note2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        submitButton = findViewById(R.id.button3);
        title = findViewById(R.id.editTextText);
        textContent = findViewById(R.id.editTextText2);
        display = findViewById(R.id.textView6);

        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // get data from user (EditText)
                String string0fTitle = title.getText().toString();
                String string0fContent = textContent.getText().toString();
                Date currentDate = new Date();

                //create data in TextNote class
                TextNote note = new TextNote();
                note.setTitle(string0fTitle); //note.title = string0fTitle;
                note.setTextContent(string0fContent); //note.textContent = string0fContent;
                note.createdDate = currentDate;

                //show data
                display.setText(note.display());
            }
        });
    }
}