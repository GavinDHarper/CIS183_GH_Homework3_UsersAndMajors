package com.example.cis183_gh_homework3_usersandmajors;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

//===================================================
// Author : Gavin Harper
// Date   : 12/3/2026
// Desc   : FindStudent is the code for filtering students based on:
//          Username, firstname, lastname, gpa, and major
//===================================================
public class FindStudent extends AppCompatActivity {


    EditText et_j_FirstName_FindStudent;
    EditText et_j_LastName_FindStudent;
    EditText et_j_Username_FindStudent;
    Spinner sp_j_GPA_FindStudent;
    Spinner sp_j_Major_FindStudent;
    ListView lv_j_FoundStudents_FindStudents;
    Button btn_j_Back_FindStudent;
    Button btn_j_Search_FindStudent;

    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_find_student);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        et_j_FirstName_FindStudent = findViewById(R.id.et_v_FirstName_FindStudent);
        et_j_LastName_FindStudent = findViewById(R.id.et_v_LastName_FindStudent);
        et_j_Username_FindStudent = findViewById(R.id.et_v_Username_FindStudent);
        sp_j_GPA_FindStudent = findViewById(R.id.sp_v_GPA_FindStudent);
        sp_j_Major_FindStudent = findViewById(R.id.sp_v_Majors_FindStudent);
        lv_j_FoundStudents_FindStudents = findViewById(R.id.lv_v_FoundStudents_FindStudent);
        btn_j_Back_FindStudent = findViewById(R.id.btn_v_back_FindStudent);
        btn_j_Search_FindStudent = findViewById(R.id.btn_v_Search_FindStudent);
        db = new DatabaseHelper(this);

        //make an array list for my major names
        ArrayList<String> majorNames = db.getAllMajorNames();
        majorNames.add(0,"Any Major");
        Integer RowLook = android.R.layout.simple_spinner_item;

        //make an adapter for my names to connect with the spinner
        ArrayAdapter<String> majorAdapter = new ArrayAdapter<>(this, RowLook, majorNames);
        Integer RowLookTwo = android.R.layout.simple_spinner_dropdown_item;

        //Set the dropdown look
        majorAdapter.setDropDownViewResource(RowLookTwo);
        //Give the adapter to the spinner
        sp_j_Major_FindStudent.setAdapter(majorAdapter);


        //GPA Ranges

        ArrayList<String> GpaRange = new ArrayList<>();

        GpaRange.add("Any GPA");
        GpaRange.add("0.0 - 1.0");
        GpaRange.add("1.0 - 2.0");
        GpaRange.add("2.0 - 3.0");
        GpaRange.add("3.0 - 4.0");

        ArrayAdapter<String> gpaAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, GpaRange);
        gpaAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        sp_j_GPA_FindStudent.setAdapter(gpaAdapter);

        SetButtonClickListeners();

    }
    private void SetButtonClickListeners()
    {
        btn_j_Back_FindStudent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                startActivity(new Intent(FindStudent.this, MainActivity.class));
            }
        });
        btn_j_Search_FindStudent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                //1   Get the first name, last name, and username from the EditTexts.
                //2   Get the selected major from the Major Spinner.
                //3   Get the selected GPA range from the GPA Spinner.
                //4   Send those values to DatabaseHelper.
                //5   Display the matching students in your ListView.

                String Fname = et_j_FirstName_FindStudent.getText().toString();
                String Lname = et_j_LastName_FindStudent.getText().toString();
                String Username = et_j_Username_FindStudent.getText().toString();
                String Major = sp_j_Major_FindStudent.getSelectedItem().toString();
                String Range = sp_j_GPA_FindStudent.getSelectedItem().toString();


                float gpaMin = 0f;
                float gpaMax = 4f;

                if (Range.equals("0.0 - 1.0"))
                {
                    gpaMin = 0f;
                    gpaMax = 1f;
                }
                else if (Range.equals("1.0 - 2.0"))
                {
                    gpaMin = 1f;
                    gpaMax = 2f;
                }
                else if (Range.equals("2.0 - 3.0"))
                {
                    gpaMin = 2f;
                    gpaMax = 3f;
                }
                else if (Range.equals("3.0 - 4.0"))
                {
                    gpaMin = 3f;
                    gpaMax = 4f;
                }
                if (Major.equals("Any Major"))
                {
                    Major = "";
                }
                ArrayList<User> results = db.SearchStudent(Fname, Lname, Username, Major, gpaMin, gpaMax);
                lv_j_FoundStudents_FindStudents.setAdapter(new SearchAdapter(FindStudent.this, results));

            }
        });
    }

}