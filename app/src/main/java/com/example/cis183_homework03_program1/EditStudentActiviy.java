package com.example.cis183_homework03_program1;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;
import static java.lang.Double.parseDouble;
import static java.lang.Integer.parseInt;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class EditStudentActiviy extends AppCompatActivity {
    private Student selectedStudent;
    private EditText pt_j_fname;
    private EditText pt_j_lname;
    private EditText pt_j_email;
    private EditText pt_j_age;
    private EditText pt_j_gpa;
    private Spinner sp_j_major;
    private Button btn_j_save;
    private Button btn_j_back;

    private DatabaseHelper db;
    private TextView errorDisplay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.edit_student);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        db = new DatabaseHelper(this);
        setVars();
        setValues();
        setClickEvents();

    }

    private void setVars() {
        selectedStudent = SessionData.getSelectedStudent();
        pt_j_fname = findViewById(R.id.editStudent_pt_v_firstName);
        pt_j_lname = findViewById(R.id.editStudent_pt_v_lastName);
        pt_j_age = findViewById(R.id.editStudent_pt_v_age);
        pt_j_email = findViewById(R.id.editStudent_pt_v_email);
        pt_j_gpa = findViewById(R.id.editStudent_pt_v_gpa);
        sp_j_major = findViewById(R.id.editStudent_sp_v_major);

        btn_j_back = findViewById(R.id.editStudent_btn_v_back);
        btn_j_save = findViewById(R.id.editStudent_btn_v_save);

        errorDisplay = findViewById(R.id.editStudent_tv_v_errorDisplay);
    }

    private void setValues()
    {
        pt_j_fname.setText(selectedStudent.getFname());
        pt_j_lname.setText(selectedStudent.getLname());
        pt_j_gpa.setText(selectedStudent.getGpa() + "");
        pt_j_email.setText(selectedStudent.getEmail());
        pt_j_age.setText(selectedStudent.getAge() + "");
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item,db.getMajorStringList());
        sp_j_major.setAdapter(adapter);
        sp_j_major.setSelection(selectedStudent.getMajor().getId() - 1);
        errorDisplay.setVisibility(GONE);
    }
    private void setClickEvents()
    {
        btn_j_save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                save();
            }
        });
        btn_j_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                goBack();
            }
        });


    }

    private void save()
    {
        if (!isValidInput())
        {
            errorDisplay.setVisibility(VISIBLE);
            return;
        }
        else errorDisplay.setVisibility(GONE); //im starting to like this formating

        Student studentToSave = new Student();
        studentToSave.setFname(pt_j_fname.getText().toString());
        studentToSave.setLname(pt_j_lname.getText().toString());
        studentToSave.setMajor(db.getMajor(sp_j_major.getSelectedItemPosition() + 1));
        studentToSave.setGpa(parseDouble(pt_j_gpa.getText().toString()));
        studentToSave.setAge(parseInt(pt_j_age.getText().toString()));
        studentToSave.setEmail(pt_j_email.getText().toString());
        studentToSave.setUserName(selectedStudent.getUserName());
        selectedStudent = studentToSave;
        db.editStudent(studentToSave);
        goBack();
    }

    private boolean isValidInput()
    {

        //if any of these then return false else return true
        if (pt_j_fname.getText().toString().equals("")) return false;
        else if (pt_j_lname.getText().toString().equals("")) return false;
        else if (pt_j_email.getText().toString().equals("")) return false;
        else if (pt_j_age.getText().toString().equals("")) return false;
        else if (pt_j_gpa.getText().toString().equals("")) return false;
        else return true;

    }
    private void goBack()
    {
        SessionData.setSelectedStudent(selectedStudent); //if it was edited then it will change but if not then it won't
        Intent back = new Intent(EditStudentActiviy.this, StudentDetails.class);
        startActivity(back);
    }

}
