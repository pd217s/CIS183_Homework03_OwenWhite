package com.example.cis183_homework03_program1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;

import androidx.constraintlayout.widget.ConstraintLayout;

import java.util.ArrayList;

public class StudentListAdapter extends BaseAdapter {

    private ArrayList<Student> students;
    private DatabaseHelper db;
    Context context;
    ConstraintLayout StudentListContraintLayout;

    StudentListAdapter(Context c, ArrayList<Student> studentListSent)
    {
        students = studentListSent;
        context =  c;


    }

    @Override
    public int getCount() {return students.size();}

    @Override
    public Object getItem(int position) {return position;}

    @Override
    public long getItemId(int position) {return position;}

    @Override
    public View getView(int position, View view, ViewGroup parent) {
        if (view == null)
        {
            LayoutInflater mInflator = (LayoutInflater) context.getSystemService(MainActivity.LAYOUT_INFLATER_SERVICE);
            view = mInflator.inflate(R.layout.student_list_view_cell, null);
        }

        StudentListContraintLayout = view.findViewById(R.id.main);

        return null;
    }
}
