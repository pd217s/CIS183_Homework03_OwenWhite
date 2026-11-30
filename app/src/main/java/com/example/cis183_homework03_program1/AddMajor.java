package com.example.cis183_homework03_program1;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AddMajor extends AppCompatActivity {

    private Button btn_j_back;
    private Button btn_j_save;
    private EditText pt_j_name;
    private EditText pt_j_prefix;
    private TextView errorDisplay;

    DatabaseHelper db;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.add_major_fixed);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        btn_j_save = findViewById(R.id.addMajor_btn_v_save);
        btn_j_back = findViewById(R.id.addMajor_btn_v_back);
        pt_j_name = findViewById(R.id.addMajor_pt_v_name);
        pt_j_prefix = findViewById(R.id.addMajor_pt_v_prefix);
        errorDisplay = findViewById(R.id.addMajor_tv_v_errorDisplay);

        errorDisplay.setVisibility(GONE);

        db =  new DatabaseHelper(this);

        setOnClickEvents();
    }

    private void setOnClickEvents()
    {
        btn_j_save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveMajor();
            }
        });
        btn_j_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(AddMajor.this, MainActivity.class));
            }
        });
    }

    private void saveMajor()
    {
        if (!validateInput())
        {
            errorDisplay.setVisibility(VISIBLE);
            return;
        }
        else errorDisplay.setVisibility(GONE);

        Major saveMajor = new Major(pt_j_name.getText().toString(), pt_j_prefix.getText().toString(), -999);
        Boolean isMajorSaved = db.addMajor(saveMajor);

        if (isMajorSaved) Log.d("isMajorSaved","saved");

        else
        {
            Log.d("isMajorSaved", "failed");
            errorDisplay.setVisibility(VISIBLE);
        }


    }
    private boolean validateInput()
    {
        if (pt_j_name.getText().toString().equals("")) return false;
        else if (pt_j_prefix.getText().toString().equals("")) return false;
        else return true;
    }
}

