package com.example.cis183_homework03_program1;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Debug;
import android.util.Log;

import java.util.ArrayList;
import java.util.Objects;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String database_name = "StudentList.db";
    private static final String STUDENTS_TABLE = "STUDENTS_TABLE";
    private static final String COLUM_STUDENTS_USERNAME = "STUDENTS_USERNAME";
    private static final String COLUM_STUDENTS_AGE = "STUDENTS_AGE";
    private static final String COLUM_STUDENTS_GPA = "STUDENTS_GPA";
    private static final String COLUM_STUDENTS_EMAIL = "STUDENTS_EMAIL";
    private static final String COLUM_STUDENTS_FNAME = "STUDENTS_FIRSTNAME";
    private static final String COLUM_STUDENTS_LNAME = "STUDENTS_LASTNAME";

    private static final String MAJOR_TABLE = "Majors";
    private static final String COLUM_MAJOR_ID = "STUDENTS_MAJOR_ID";
    private static final String COLUM_MAJOR_NAME = "STUDENTS_MAJOR_NAME";
    private static final String COLUM_MAJOR_PREFIX = "STUDENTS_MAJOR_PREFIX";


    public DatabaseHelper(Context c)
    {
        super(c, database_name, null, 7);
    }


    @Override
    public void onCreate(SQLiteDatabase db) {

        String comand = "CREATE TABLE " + MAJOR_TABLE + " (" + COLUM_MAJOR_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " + COLUM_MAJOR_NAME + " VARCHAR(50), " + COLUM_MAJOR_PREFIX + " VARCHAR(50));";
        db.execSQL(comand);
        comand = "CREATE TABLE " + STUDENTS_TABLE + " (" +   COLUM_STUDENTS_USERNAME + " VARCHAR(50) PRIMARY KEY, " + COLUM_STUDENTS_AGE + " INT, " + COLUM_STUDENTS_GPA + " DOUBLE, "
            + COLUM_STUDENTS_EMAIL + " VARCHAR(50) , " + COLUM_STUDENTS_FNAME + " VARCHAR(50), " + COLUM_STUDENTS_LNAME + " VARCHAR (50), " + COLUM_MAJOR_ID +  " INT, " + " FOREIGN KEY (" + COLUM_MAJOR_ID + ") REFERENCES " + MAJOR_TABLE + " " + "(" + COLUM_MAJOR_ID + ")); " ;
        db.execSQL(comand);

        ContentValues majorCv = new ContentValues();
        majorCv.put(COLUM_MAJOR_NAME, "Computer Science");
        majorCv.put(COLUM_MAJOR_PREFIX, "CS");
        db.insert(MAJOR_TABLE, null, majorCv);

        majorCv.put(COLUM_MAJOR_NAME, "English");
        majorCv.put(COLUM_MAJOR_PREFIX, "ENGL");
        db.insert(MAJOR_TABLE, null, majorCv);

        majorCv.put(COLUM_MAJOR_NAME, "piano");
        majorCv.put(COLUM_MAJOR_PREFIX, "ART");
        db.insert(MAJOR_TABLE, null, majorCv);

        majorCv.put(COLUM_MAJOR_NAME, "into to art");
        majorCv.put(COLUM_MAJOR_PREFIX, "ART");
        db.insert(MAJOR_TABLE, null, majorCv);


        ContentValues studentCv = new ContentValues();
        studentCv.put(COLUM_STUDENTS_USERNAME, "human123");
        studentCv.put(COLUM_STUDENTS_AGE, 20);
        studentCv.put(COLUM_STUDENTS_GPA, 3.75);
        studentCv.put(COLUM_STUDENTS_EMAIL, "jdoe@yahoo.com");
        studentCv.put(COLUM_STUDENTS_FNAME, "guy");
        studentCv.put(COLUM_STUDENTS_LNAME, "dude");
        studentCv.put(COLUM_MAJOR_ID, 4);
        db.insert(STUDENTS_TABLE, null, studentCv);

        studentCv.put(COLUM_STUDENTS_USERNAME, "Nemo217s");
        studentCv.put(COLUM_STUDENTS_AGE, 19);
        studentCv.put(COLUM_STUDENTS_GPA, 4);
        studentCv.put(COLUM_STUDENTS_EMAIL, "nemo217@gmail.com");
        studentCv.put(COLUM_STUDENTS_FNAME, "Owen");
        studentCv.put(COLUM_STUDENTS_LNAME, "White");
        studentCv.put(COLUM_MAJOR_ID, 1);
        db.insert(STUDENTS_TABLE, null, studentCv);

        studentCv.put(COLUM_STUDENTS_USERNAME, "hpLovecraft");
        studentCv.put(COLUM_STUDENTS_AGE, 20);
        studentCv.put(COLUM_STUDENTS_GPA, 2.6);
        studentCv.put(COLUM_STUDENTS_EMAIL, "benWilson@firefox.com");
        studentCv.put(COLUM_STUDENTS_FNAME, "Ben");
        studentCv.put(COLUM_STUDENTS_LNAME, "Wislon");
        studentCv.put(COLUM_MAJOR_ID, 2);
        db.insert(STUDENTS_TABLE, null, studentCv);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + STUDENTS_TABLE);
        db.execSQL("DROP TABLE IF EXISTS " + MAJOR_TABLE);
        onCreate(db);
    }
    public boolean addStudent(Student student)
    {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor studentCursor = db.rawQuery("SELECT * FROM " + STUDENTS_TABLE, null);
        while (studentCursor.moveToNext()) {
            String username = studentCursor.getString(0);
            if (Objects.equals(student.getUserName(), username))
            {
                studentCursor.close();
                db.close();
                return false;
            }

        }

        db.close();

        db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COLUM_STUDENTS_USERNAME, student.getUserName());
        cv.put(COLUM_STUDENTS_AGE, student.getAge());
        cv.put(COLUM_STUDENTS_GPA, student.getGpa());
        cv.put(COLUM_STUDENTS_EMAIL, student.getEmail());
        cv.put(COLUM_STUDENTS_FNAME, student.getFname());
        cv.put(COLUM_STUDENTS_LNAME, student.getLname());
        Log.d("student to save", "id " + student.getMajor().getId());
//        Log.d("student to save", "name " + student.getMajor().getName());
//        Log.d("student to save", "prefix " + student.getMajor().getPrefix());
        cv.put(COLUM_MAJOR_ID, student.getMajor().getId());
        db.insert(STUDENTS_TABLE, null, cv);
        db.close();
        return true;
    }

    public boolean addMajor(Major major)
    {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor majorCursor = db.rawQuery("SELECT * FROM " + MAJOR_TABLE, null);
        while (majorCursor.moveToNext())
        {
            String name = majorCursor.getString(1);
            String prefix = majorCursor.getString(2);
            Log.d("Major checker", "major name" + major.getName() + " saved name " + name + " major prefix " +major.getPrefix() + " saved prefix " + prefix );

            if (Objects.equals(major.getName(), name) && Objects.equals(major.getPrefix(), prefix))
                return false;
        }

        db.close();

        //if it gets to this point then it does not exist
        db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COLUM_MAJOR_NAME, major.getName());
        cv.put(COLUM_MAJOR_PREFIX, major.getPrefix());
        db.insert(MAJOR_TABLE, null, cv);
        db.close();
        return true;
    }

    public ArrayList<String> getMajorStringList()
    {
        ArrayList<String> savedMajorsListArray = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor majorCursor = db.rawQuery("SELECT * FROM " + MAJOR_TABLE, null);
        while (majorCursor.moveToNext())
        {
            String stringToSave;
            String name = majorCursor.getString(1);
            String prefix = majorCursor.getString(2);
            stringToSave = prefix + " " + name;
            savedMajorsListArray.add(stringToSave);
        }
        return savedMajorsListArray;
    }

    public ArrayList<Student> getStudentArrayList()
    {
        ArrayList<Student> students = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor studentCursor = db.rawQuery("SELECT * FROM " + STUDENTS_TABLE, null);
        while (studentCursor.moveToNext())
        {
            Student studentToSave;
            String userName = studentCursor.getString(0);
            int age = studentCursor.getInt(1);
            double gpa = studentCursor.getDouble(2);
            String email = studentCursor.getString(3);
            String fname = studentCursor.getString(4);
            String lname = studentCursor.getString(5);
            Major major = getMajor(studentCursor.getInt(6));
            studentToSave = new  Student(userName, age, gpa, email, fname, lname, major);
            students.add(studentToSave);
        }

        studentCursor.close();
        db.close();

        return students;
    }
    public Major getMajor(int majorIdSent)
    {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + MAJOR_TABLE + " WHERE " + COLUM_MAJOR_ID + " = " + majorIdSent, null);
        Major major;
        if (cursor.moveToFirst())
            major = new Major(cursor.getString(1), cursor.getString(2), cursor.getInt(0));
        else
            major= new Major(null, null, -999);
        cursor.close();

        return major;
    }

    public void editStudent(Student student)
    {
        SQLiteDatabase db = this.getWritableDatabase();
        String username = student.getUserName();
        String fname = student.getFname();
        String lname = student.getLname();
        String userName = student.getUserName();
        String email = student.getEmail();
        int age = student.getAge();
        double gpa = student.getGpa();
        int major = student.getMajor().getId();

        String SQLcomand = "UPDATE " + STUDENTS_TABLE + " SET " + COLUM_STUDENTS_FNAME + " = '" +
                fname + "', " + COLUM_STUDENTS_EMAIL + " = '" + email + "', " + COLUM_STUDENTS_LNAME
                + " = '" + lname + "', " + COLUM_STUDENTS_AGE + " = '" + age + "', " + COLUM_STUDENTS_GPA
                + " = '" + gpa + "', " + COLUM_MAJOR_ID + " = '" + major + "' WHERE "
                + COLUM_STUDENTS_USERNAME + " = '" + username + "';";
        db.execSQL(SQLcomand);
        db.close();
    }

}
