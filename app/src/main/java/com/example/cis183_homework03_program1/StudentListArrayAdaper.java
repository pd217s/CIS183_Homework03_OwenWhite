package com.example.cis183_homework03_program1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;

public class StudentListArrayAdaper extends ArrayAdapter<Student> {
    public StudentListArrayAdaper (Context context, int recorce, ArrayList<Student> studentList)
    {
        super(context, recorce, studentList);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        Student student = getItem(position);

        if (convertView == null)
        {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.student_list_view_cell, parent, false);
        }

        TextView fnameTv = convertView.findViewById(R.id.STLA_tv_fnameEdit);
        TextView lnameTv = convertView.findViewById(R.id.STLA_tv_lnameEdit);
        TextView usernameTv = convertView.findViewById(R.id.STL_tv_usernameEdit);

        fnameTv.setText(student.getFname());
        lnameTv.setText(student.getLname());
        usernameTv.setText(student.getUserName());
        return convertView;
    }
}
