package com.example.cis183_homework03_program1;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import static java.lang.Double.parseDouble;
import static java.lang.Integer.parseInt;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Objects;

public class searchStudentActivity extends AppCompatActivity {
    private Button btn_j_back;
    private Button btn_j_search;
    private ListView lv_j_studentList;
    private TextView tv_j_input1;
    private TextView tv_j_input2;
    private ArrayList<Student> allStudents;
    private ArrayList<Student> currentDisplayStudents;
    private Spinner sp_j_searchType;
    private Spinner sp_j_majorSelctor;
    private DatabaseHelper db;
    private int selectedSearch;
    private TextView errorDisplay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.search_for_student);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        db = new DatabaseHelper(this);
        setVariables();
        setOnClickEvents();
    }

    private void setVariables()
    {
        btn_j_back = findViewById(R.id.searchForStudent_btn_v_back);
        btn_j_search = findViewById(R.id.searchForStudent_btn_v_search);
        lv_j_studentList = findViewById(R.id.searchForStudent_lv_v_studentList);
        tv_j_input1 = findViewById(R.id.searchForStudent_pt_v_searchKey);
        tv_j_input2 = findViewById(R.id.searchForStudent_pt_v_searchKey2);
        allStudents = db.getStudentArrayList();
        sp_j_searchType = findViewById(R.id.searchForStudent_sp_v_selectType);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item,getOptions());
        sp_j_searchType.setAdapter(adapter);
        sp_j_majorSelctor = findViewById(R.id.searchForStudent_sp_v_major);
        ArrayAdapter<String> adapter2 = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item,db.getMajorStringList());
        sp_j_majorSelctor.setAdapter(adapter2);
        selectedSearch = 1;
        errorDisplay = findViewById(R.id.searchForStudent_tv_v_errorDisplay);
        errorDisplay.setVisibility(GONE);
        setSearch_Name();
    }
    private ArrayList<String> getOptions() //pet peeve of mine is code bloat I dont like looking at it
    {
        ArrayList<String> options = new ArrayList<>();
        options.add("Name"); //1
        options.add("username"); //2
        options.add("major"); //3
        options.add("gpa"); //4
        return options;
    }

    private void setOnClickEvents()
    {
        sp_j_searchType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if ((position + 1) == 1)
                    setSearch_Name();
                else if ((position + 1) == 2)
                    setSearch_userName();
                else if ((position + 1) == 3)
                    setSearch_Major();
                else if ((position + 1) == 4)
                    setSearch_gpa();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        btn_j_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent back = new Intent(searchStudentActivity.this, StudentDetails.class);
                startActivity(back);
            }
        });
        btn_j_search.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                search();
            }
        });
        lv_j_studentList.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id)
            {
                Student selectedStudent = currentDisplayStudents.get(position);
                Log.d("selcted Student", selectedStudent.getUserName());
                SessionData.setSelectedStudent(selectedStudent);
                Intent showDetails = new Intent(getApplicationContext(), StudentDetails.class);
                startActivity(showDetails);
            }
        });
    }
    private void search()
    {
        if (selectedSearch == 1)
            search_name();
        else if (selectedSearch == 2)
            search_username();
        else if (selectedSearch == 3)
            search_major();
        else if (selectedSearch == 4)
            search_gpa();
    }

    private void search_name()
    {
        if (tv_j_input1.getText().toString().equals("") || tv_j_input2.getText().toString().equals(""))
        {
            errorDisplay.setVisibility(VISIBLE);
            return;
        }
        else
            errorDisplay.setVisibility(GONE);


        ArrayList<Student> studentsToShow = new ArrayList<>();
        for (Student student : allStudents)
        {
            if (compareStrings(student.getFname(), tv_j_input1.getText().toString()) && compareStrings(student.getLname(), tv_j_input2.getText().toString()))
                studentsToShow.add(student);
        }
        currentDisplayStudents= studentsToShow;
        updateDisplay();
    }
    private void search_username()
    {
        if (tv_j_input1.getText().toString().equals(""))
        {
            errorDisplay.setVisibility(VISIBLE);
            return;
        }
        else
            errorDisplay.setVisibility(GONE);

        ArrayList<Student> studentsToShow = new ArrayList<>();
        for (Student student : allStudents)
        {
            if (compareStrings(student.getUserName(), tv_j_input1.getText().toString()))
                studentsToShow.add(student);
        }
        currentDisplayStudents = studentsToShow;
        updateDisplay();
    }
    private void search_major()
    {
        int majorId = sp_j_majorSelctor.getSelectedItemPosition() + 1;
        ArrayList<Student> studentsToShow = new ArrayList<>();
        for (Student student : allStudents)
        {
            if (student.getMajor().getId() == majorId)
                studentsToShow.add(student);
        }
        currentDisplayStudents = studentsToShow;
        updateDisplay();
    }
    private void search_gpa()
    {
        if (tv_j_input1.getText().toString().equals("") || tv_j_input2.getText().toString().equals("")) //dont run if these have nothing
        {
            errorDisplay.setVisibility(VISIBLE);
            return;
        }
        else
            errorDisplay.setVisibility(GONE);

        double min = parseDouble(tv_j_input1.getText().toString());
        double max = parseDouble(tv_j_input2.getText().toString());
        ArrayList<Student> studentsToShow = new ArrayList<>();
        for (Student student : allStudents)
        {
            if (student.getGpa() >= min && student.getGpa()<= max)
                studentsToShow.add(student);
        }
        currentDisplayStudents = studentsToShow;
        updateDisplay();
    }

    private void updateDisplay(){

        tv_j_input1.setText("");
        tv_j_input2.setText("");
        StudentListArrayAdaper adapter = new StudentListArrayAdaper(this, 0, currentDisplayStudents);
        lv_j_studentList.setAdapter(adapter);
    }
    private void setSearch_gpa()
    {
        selectedSearch = 4;
        tv_j_input1.setVisibility(VISIBLE);
        tv_j_input1.setHint("low");
        tv_j_input2.setVisibility(VISIBLE);
        tv_j_input2.setHint("high");
        sp_j_majorSelctor.setVisibility(GONE);
    }
    private void setSearch_userName()
    {
        selectedSearch = 2;
        tv_j_input1.setVisibility(VISIBLE);
        tv_j_input1.setHint("Username");
        tv_j_input2.setVisibility(GONE);
        sp_j_majorSelctor.setVisibility(GONE);

    }
    private void setSearch_Name()
    {
        selectedSearch = 1;
        tv_j_input1.setVisibility(VISIBLE);
        tv_j_input1.setHint("First Name");
        tv_j_input2.setVisibility(VISIBLE);
        tv_j_input2.setHint("Last Name");
        sp_j_majorSelctor.setVisibility(GONE);
    }
    private void setSearch_Major()
    {
        selectedSearch = 3;
        tv_j_input1.setVisibility(GONE);
        tv_j_input2.setVisibility(GONE);
        sp_j_majorSelctor.setVisibility(VISIBLE);
    }
    private boolean compareStrings(String a, String b)
    {
        if (Objects.equals(a.toUpperCase(), b.toUpperCase()))
            return true;
        else
            return false;
    }
}
