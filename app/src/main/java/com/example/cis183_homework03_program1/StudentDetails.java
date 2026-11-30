package com.example.cis183_homework03_program1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class StudentDetails extends AppCompatActivity {
    private Student selectedStudent;
    private TextView tv_j_fname;
    private TextView tv_j_lname;
    private TextView tv_j_username;
    private TextView tv_j_age;
    private TextView tv_j_gpa;
    private TextView tv_j_email;
    private TextView tv_j_major;

    private Button btn_j_back;
    private Button btn_j_editStudent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.student_info);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        setVariables();
        setValues();
        setButtons();


    }

    private void setVariables ()
    {
        selectedStudent = SessionData.getSelectedStudent();
        tv_j_fname = findViewById(R.id.studentInfo_tv_v_firstName);
        tv_j_lname = findViewById(R.id.studentInfo_tv_v_lastName);
        tv_j_email = findViewById(R.id.studentInfo_tv_v_email);
        tv_j_age = findViewById(R.id.studentInfo_tv_v_age);
        tv_j_gpa = findViewById(R.id.studentInfo_tv_v_gpa);
        tv_j_major = findViewById(R.id.studentInfo_tv_v_major);
        tv_j_username = findViewById(R.id.studentInfo_tv_v_userName);

        btn_j_editStudent = findViewById(R.id.studentInfo_btn_v_edit);
        btn_j_back = findViewById(R.id.studentInfo_btn_v_back);
    }

    private void setValues()
    {
        tv_j_fname.setText(selectedStudent.getFname());
        tv_j_lname.setText(selectedStudent.getLname());
        tv_j_major.setText(selectedStudent.getMajor().getPrefix() + " " + selectedStudent.getMajor().getName());
        tv_j_username.setText(selectedStudent.getUserName());
        tv_j_gpa.setText("" + selectedStudent.getGpa()); //simple get around
        tv_j_age.setText("" + selectedStudent.getAge());
        tv_j_email.setText(selectedStudent.getEmail());
    }
    private void setButtons()
    {
        btn_j_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent backToMain = new Intent(StudentDetails.this, MainActivity.class);
                startActivity(backToMain);
            }
        });
        btn_j_editStudent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent editStudentView = new Intent(StudentDetails.this, EditStudentActiviy.class);
                startActivity(editStudentView);
            }
        });
    }

}
