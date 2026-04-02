package com.example.first_app;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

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
        //set up view items
        setup();


    }

    private void setup(){
        ListView studentsLV;
        Spinner gradesSpinner;
        EditText nameEdtTxt;
        Button searchBtn;
        TextView resultsTxt;
        TextView titleTxt;
        TextView searchTxt;

        studentsLV = findViewById(R.id.studentsLV);
        gradesSpinner = findViewById(R.id.gradesSpinner);
        nameEdtTxt = findViewById(R.id.nameEdtTxt);
        searchBtn = findViewById(R.id.SearchBtn);
        resultsTxt = findViewById(R.id.resultsTxt);
        titleTxt = findViewById(R.id.titleTxt);
        searchTxt = findViewById(R.id.searchTxt );

    }
}