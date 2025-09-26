package com.yourdomain.yourappname;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    TextView textViewName, textViewId, textViewTopic;
    Button buttonBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        textViewName = findViewById(R.id.textViewName);
        textViewId = findViewById(R.id.textViewId);
        textViewTopic = findViewById(R.id.textViewTopic);
        buttonBack = findViewById(R.id.buttonBack);

        String name = getIntent().getStringExtra(MainActivity.EXTRA_NAME);
        String studentId = getIntent().getStringExtra(MainActivity.EXTRA_STUDENT_ID);
        String researchTopic = getIntent().getStringExtra(MainActivity.EXTRA_RESEARCH_TOPIC);

        textViewName.setText("Name: " + name);
        textViewId.setText("Student ID: " + studentId);
        textViewTopic.setText("Research Topic: " + (researchTopic.isEmpty() ? "N/A" : researchTopic));

        // back button action
        buttonBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // closes ProfileActivity and returns to MainActivity
            }
        });
    }
}
