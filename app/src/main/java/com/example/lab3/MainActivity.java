package com.example.lab3;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button aboutMeButton;
    Button addNoteButton;
    ImageView logo;
    Button displayNoteButton;
    ProgressBar progressBar;

    @SuppressLint({"MissingInflatedId", "WrongViewCast"})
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

        aboutMeButton = findViewById(R.id.button); //event source
        logo = findViewById(R.id.imageView);
        logo.setImageResource(R.drawable.notelogo);

        aboutMeButton.setOnClickListener(new View.OnClickListener() { //event listener
            @Override
            public void onClick(View view) { //event handler
                //do some thing : change to "about me" page
                System.out.println("Clickkkkkk");
                Intent aboutMeAct = new Intent(getApplicationContext(), AboutMeActivity2.class);
                startActivity(aboutMeAct);

            }
        });

        addNoteButton = findViewById(R.id.Button2);
        addNoteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //go to AboutMeActivity
                System.out.println("Clickkkkkk");
                Intent addNoteAct = new Intent(getApplicationContext(), AddNoteActivity2.class);
                startActivity(addNoteAct);

            }
        });

        progressBar = findViewById(R.id.progressBar);
        progressBar.setVisibility(View.GONE);
        displayNoteButton = findViewById(R.id.displaybutton);
        displayNoteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //1.show progress bar
                progressBar.setVisibility(View.VISIBLE);
                //2.create thread
                new Thread(() -> {

                    //2.1 delay/sleep 2 seconds
                    try {
                        Thread.sleep(2000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    //2.2 load data from database
                    //2.3 back to main thread
                    runOnUiThread(() -> {
                        //2.4 remove progress bar
                        progressBar.setVisibility(View.GONE);
                        //2.5 go to AddNoteActivity
                        Intent displayNoteAct = new Intent(getApplicationContext(), DisplayNoteActivity.class);
                        startActivity(displayNoteAct);
                    });
                }).start();
            }
        });
    }
}

//    public static void main(String[] args) {
////        Note note1 = new Note();
////        Note noteToKim = new Note();
////
////        note1.title = "MyDay";
////        note1.context = "I Have a good day , I very happy.";
////        note1.createdDate = "18/07/2025";
////        note1.getSummary();
////        noteToKim.title = "How are you Kim";
////        noteToKim.context = "How are you Kim? , You Okay?";
////        noteToKim.createdDate = "19/07/2025";
////        noteToKim.getSummary();
//
//        TextNote textNote1 = new TextNote();
//        textNote1.setTitle("OOP homework");
//        //textNote1.textContent = "Do Lab4 and sent in the Google classroom.";
//        textNote1.setTextContent("Do Lab4 and sent in the Google classroom.");
//        textNote1.setCreatedDate("16 June 2025");
//        textNote1.display();
//
//        User userA = new User();
//        User userB = new User();
//
//        userA.setUsername("Abunabi");
//        userA.setEmail("Abunabilnwza002@gmail.com");
//        userA.setAge(31);
//        userA.setRole("Lawyer");
//        userA.setDateLogin("11/02/1999");
//        userA.login();
//        userA.write();
//        userA.updateProfile();
//        userA.logout();
//
//        userB.setUsername("Kamiaotumpud");
//        userB.setEmail("Kamiaotumpad_HanSomeAndTheCool@gmail.com");
//        userB.setAge(89);
//        userB.setRole("singer");
//        userB.setDateLogin("29/02/2028");
//        userB.resetPassword();
//        userB.login();
//        userB.write();
//        userB.updateProfile();
//        userB.logout();
//
//        ChecklistNote checklist = new ChecklistNote();
//        checklist.setTitle("My Days");
//        checklist.setCreatedDate("07/08/2025");
//        List<String> items = new ArrayList<>();
//        items.add("Work homework");
//        items.add("Listen music");
//        items.add("Sleep");
//        checklist.setItemList(items);
//        checklist.display();
//    }
//}
//    public static void main(String[] args) {
////        Note noteD = new Note();
////        Note noteI = new Note();
////
////
////        noteD.title = "Happy Friday";
////        noteD.content = "Good morning";
////        noteD.createdDate = "18/7/2568";
////        noteD.getSummary();
////
////        noteI.title = "Happy Monday";
////        noteI.content = "Good Afternoon";
////        noteI.createdDate = "21/7/2568";
////        noteI.getSummary();
//
//        TextNote textNote1 = new TextNote();
//        textNote1.title = "OOP homework";
//        //textNote1.textContent = "Do lab4 and sent in the Google classroom.";
//        textNote1.setTextContent("Do lab4 and sent in the Google classroom.");
//        textNote1.createdDate = "16 June 2025";
//        textNote1.display();
//
//        User userU = new User();
//        User userI = new User();
//
//
//        userU.username = "Kimzaza";
//        userU.email = "kimzaza@gmail.com";
//        userU.firstName = "Natthaphan";
//        userU.lastName = "Phanchan";
//        userU.lastLoginDate = "17/7/2568";
//        userU.getUsername();
//        userU.getEmail();
//        userU.getFirstName();
//        userU.getLastName();
//        userU.getLastLoginDate();
//
//        userI.username = "lnwza000";
//        userI.email = "lnwza000@gmail.com";
//        userI.firstName = "Rohan";
//        userI.lastName = "Saha";
//        userI.lastLoginDate = "18/7/2568";
//        userI.getUsername();
//        userI.getEmail();
//        userI.getFirstName();
//        userI.getLastName();
//        userI.getLastLoginDate();
//    }
//}