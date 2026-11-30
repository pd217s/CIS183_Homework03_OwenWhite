package com.example.cis183_homework03_program1;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private Button btn_j_addMajor;
    private Button btn_j_addStudent;
    private Button btn_j_search;
    private ListView lv_j_studentList;
    private ArrayList<Student> studentsArrayList;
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

        // 1. Initialize DatabaseHelper
        DatabaseHelper dbHelper = new DatabaseHelper(this);
//        dbHelper.debugLogAllData();
        btn_j_addMajor = findViewById(R.id.main_btn_v_addMajor);
        lv_j_studentList = findViewById(R.id.main_lv_v_studentList);
        btn_j_addStudent = findViewById(R.id.main_btn_v_addStudent);
        studentsArrayList = dbHelper.getStudentArrayList();
        btn_j_search = findViewById(R.id.main_btn_v_searchForStudent);
        StudentListArrayAdaper adapter = new StudentListArrayAdaper(this, 0, studentsArrayList);
//        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, dbHelper.getMajorStringList());
        lv_j_studentList.setAdapter(adapter);


        lv_j_studentList.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id)
            {
                Student selectedStudent = studentsArrayList.get(position);
                Log.d("selcted Student", selectedStudent.getUserName());
                SessionData.setSelectedStudent(selectedStudent);
                Intent showDetails = new Intent(getApplicationContext(), StudentDetails.class);
                startActivity(showDetails);
            }
        });




        btn_j_addMajor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, AddMajor.class));
                Log.d("errorCheck","tried to open the add major screen");

            }
        });
        btn_j_addStudent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, AddStudentActivity.class));
            }
        });
        btn_j_search.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, searchStudentActivity.class));
            }
        });
    }
}