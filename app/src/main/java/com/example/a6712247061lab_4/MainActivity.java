package com.example.a6712247061lab_4;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.w3c.dom.Text;

public class MainActivity extends AppCompatActivity {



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
    }
    public static  void main(String[] args) {
     /* Note note1 = new Note();
        User user = new User();

        note1.title = "lalala";
        note1.context = "situation";
        note1.createdDate = 20092555;*/

        /*TextNote textNote1 = new TextNote();
        textNote1.title = "lalala";
        // textNote1.textContent = "situation";
        textNote1.setTextContent = "situation";
        textNote1.createdDate = 20092555;
        textNote1.display();

        User user1;
        User.Name = "Chayaphat";
        User.Birthday = "24102548";

        Note.createdDate();
        Note.birthday();*/
        User user1 = new TextUser();
        user1.Name = "Chayaphat";
        user1.Birthday = "2410";
        user1.getSummary();

        TextNote textNote1 = new TextNote();
        textNote1.title = "OOP homework";
        // textNote1.textContent = "Do Lab4 and sent in the Google classroom.";
        textNote1.setTextContent("Do Lab4 and sent in the Google classroom.");
        textNote1.createdDate = "16 June 2025";

    }

}



