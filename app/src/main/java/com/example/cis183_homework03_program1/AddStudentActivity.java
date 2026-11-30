package com.example.cis183_homework03_program1;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;
import static java.lang.Double.parseDouble;
import static java.lang.Integer.parseInt;

import android.content.Intent;
import android.os.Bundle;
import android.os.Debug;
import android.util.Log;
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

public class AddStudentActivity extends AppCompatActivity {
    private Button btn_j_save;
    private Button btn_j_back;
    private EditText pt_j_fname;
    private EditText pt_j_lname;
    private EditText pt_j_username;
    private EditText pt_j_age;
    private EditText pt_j_email;
    private EditText pt_j_gpa;
    private Spinner sp_j_major;
    private DatabaseHelper db;

    private TextView errorDisplay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.add_student_screen);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btn_j_save = findViewById(R.id.addStudent_btn_save);
        btn_j_back = findViewById(R.id.addStudent_btn_back);
        sp_j_major = findViewById(R.id.addStudent_sp_v_major);
        pt_j_fname = findViewById(R.id.addStudent_pt_v_firstName);
        pt_j_lname = findViewById(R.id.addStudent_pt_v_lastName);
        pt_j_age = findViewById(R.id.addStudent_pt_v_age);
        pt_j_username = findViewById(R.id.addStudent_pt_v_userName);
        pt_j_email = findViewById(R.id.addStudent_pt_v_email);
        pt_j_gpa = findViewById(R.id.addStudent_pt_v_gps);
        errorDisplay = findViewById(R.id.addStudent_tv_v_errorDisplay);

        errorDisplay.setVisibility(GONE);



        db = new DatabaseHelper(this);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item,db.getMajorStringList());
        adapter.setDropDownViewResource(android.R.layout.select_dialog_singlechoice);
        sp_j_major.setAdapter(adapter);
        setClickEvents();
    }
    private void setClickEvents()
    {
        btn_j_save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveStudent();
            }
        });
        btn_j_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(AddStudentActivity.this, MainActivity.class));
            }
        });
    }

    private void saveStudent ()
    {
        if (!validate())
        {
            errorDisplay.setVisibility(VISIBLE);
            return;
        }
        else errorDisplay.setVisibility(GONE);

        Student studentToSave = new Student();
        studentToSave.setFname(pt_j_fname.getText().toString());
        studentToSave.setLname(pt_j_lname.getText().toString());
        studentToSave.setAge(parseInt(pt_j_age.getText().toString())); //thank god for whoever mad the function parse int and double
        studentToSave.setGpa(parseDouble(pt_j_gpa.getText().toString()));
        studentToSave.setEmail(pt_j_email.getText().toString());
        studentToSave.setUserName(pt_j_username.getText().toString());
        studentToSave.setMajor(new Major("", "", sp_j_major.getSelectedItemPosition() + 1));
        Log.d("selectedMajor position ", sp_j_major.getId() + 1 + "");
        db.addStudent(studentToSave);
    }

    private boolean validate()
    {
        if (pt_j_fname.getText().toString().equals("")) return false;
        else if (pt_j_lname.getText().toString().equals("")) return false;
        else if (pt_j_age.getText().toString().equals("")) return false;
        else if (pt_j_email.getText().toString().equals("")) return false;
        else if (pt_j_username.getText().toString().equals("")) return false;
        else if (pt_j_gpa.getText().toString().equals("")) return false;
        else return true;
    }
}
