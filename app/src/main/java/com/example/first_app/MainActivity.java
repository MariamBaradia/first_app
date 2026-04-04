package com.example.first_app;

import android.os.Bundle;
import android.view.View;
import android.widget.Adapter;
import android.widget.AdapterView;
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
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ListView studentsLV;
    private Spinner gradesSpinner;
    private EditText nameEdtTxt;
    private Button searchBtn;
    private TextView resultsTxt;
    private TextView titleTxt;
    private StudentDA studentDA = null;
    private List<Student> allStudents = null;
    private ArrayAdapter<Student> adapter = null;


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
        try {
            studentDA = new StudentDA(getAssets().open("students.txt"));
            allStudents = studentDA.getStudents();
            adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, allStudents);
            studentsLV.setAdapter(adapter);
        } catch (IOException e) {
            //error handling if file not found or any I/O exception
            resultsTxt.setText("Students Data File Can't be Found");
        }

        // search filtration

        searchBtn.setOnClickListener(v->{


            // reset all students array
            allStudents = studentDA.getStudents();
            List<Student> filteredStudents = new ArrayList<>(allStudents);

            //by name first
            String name = nameEdtTxt.getText().toString().trim();
            if(!name.isBlank() && allStudents != null && studentDA != null){
                filteredStudents = studentDA.getStudentByName(filteredStudents, name);

            }

            //then by grade
            String grade = gradesSpinner.getSelectedItem().toString();
            if(studentDA != null  && allStudents != null){
                int min = 0, max = 100;
                switch (grade){
                    case "90-100": min = 90;break;
                    case "85-90": min = 85; max = 90; break;
                    case "75-85": min = 75; max = 85; break;
                    case "60-75": min = 60; max = 75; break;
                    case "55": min = 55; max = 60; break;
                    case "50": max = 50; break;
                }

                filteredStudents = studentDA.getStudentsWithGrades(filteredStudents,min,max);
            }

            // check null for filtered list and show message
            if(filteredStudents == null || filteredStudents.isEmpty()){
                resultsTxt.setText("There are no results for this Search");
                filteredStudents = new ArrayList<>();
            }else{
                resultsTxt.setText("");
            }

            //update view list
            adapter.clear();
            adapter.addAll(filteredStudents);
            adapter.notifyDataSetChanged();

        });

        studentsLV.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Student selectedStudent = (Student) studentsLV.getItemAtPosition(position);
                String result = selectedStudent.getId() + " , " + selectedStudent.getName() + " , " + selectedStudent.getGrade();
                resultsTxt.setText(result);
            }
        });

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