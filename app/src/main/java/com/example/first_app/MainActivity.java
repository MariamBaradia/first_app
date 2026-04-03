package com.example.first_app;

import android.os.Bundle;
import android.widget.Adapter;
import android.widget.ArrayAdapter;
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

import com.example.first_app.dataaccess.Student;
import com.example.first_app.dataaccess.StudentDA;

import java.io.FileNotFoundException;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ListView studentsLV;
    private Spinner gradesSpinner;
    private EditText nameEdtTxt;
    private Button searchBtn;
    private TextView resultsTxt;
    private TextView titleTxt;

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

        //showing data in the list view
        StudentDA studentDA = null;
        try {
            studentDA = new StudentDA();
        } catch (FileNotFoundException e) {
            resultsTxt.setText("Students Data File Can't be Found");
        }
        List<Student> allStudents = studentDA.getStudents();

        ArrayAdapter<Student> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, allStudents);
        studentsLV.setAdapter(adapter);

    }

    private void setup(){

        studentsLV = findViewById(R.id.studentsLV);
        gradesSpinner = findViewById(R.id.gradesSpinner);
        nameEdtTxt = findViewById(R.id.nameEdtTxt);
        searchBtn = findViewById(R.id.SearchBtn);
        resultsTxt = findViewById(R.id.resultsTxt);
        titleTxt = findViewById(R.id.titleTxt);

    }
}