package com.example.cis183_gh_homework3_usersandmajors;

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

import java.util.ArrayList;


//===================================================
// Author : Gavin Harper
// Date   : 12/3/2026
// Desc   : Student details allows for information about a user in the database
//          to be changed and be persistent. Users cannot change their username (PK)
//===================================================
public class StudentDetails extends AppCompatActivity {
    TextView tv_j_username;
    TextView tv_j_Error;
    TextView tv_j_Saved;
    EditText et_j_fname;
    EditText et_j_lname;
    EditText et_j_email;
    EditText et_j_age;
    EditText et_j_gpa;
    Spinner sp_j_major;
    Button btn_j_back;
    Button btn_j_save;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_student_details);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tv_j_username = findViewById(R.id.tv_v_username_details);
        tv_j_Error = findViewById(R.id.tv_v_Error_details);
        tv_j_Saved = findViewById(R.id.tv_v_saved_details);
        et_j_fname = findViewById(R.id.et_v_fname_details);
        et_j_lname = findViewById(R.id.et_v_lname_details);
        et_j_email = findViewById(R.id.et_v_email_details);
        et_j_age = findViewById(R.id.et_v_Age_details);
        et_j_gpa = findViewById(R.id.et_v_GPA_details);
        sp_j_major = findViewById(R.id.sp_v_Major_details);
        btn_j_back = findViewById(R.id.btn_v_back_details);
        btn_j_save = findViewById(R.id.btn_v_edit_details);
        db = new DatabaseHelper(this);
        showStudent();
        buttonClickListeners();
    }

    private void showStudent()
    {
        User u = SessionData.getSelectedUser();
        tv_j_username.setText(u.getUsername());
        et_j_fname.setText(u.getFname());
        et_j_lname.setText(u.getLname());
        et_j_email.setText(u.getEmail());
        et_j_age.setText(String.valueOf(u.getAge()));
        et_j_gpa.setText(String.valueOf(u.getGpa()));

        ArrayList<String> majors = db.getAllMajorNames();

        int rowDisplay = android.R.layout.simple_spinner_dropdown_item;
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, rowDisplay, majors);
        sp_j_major.setAdapter(adapter);
        sp_j_major.setSelection(majors.indexOf(u.getMajorName()));
    }
    private void buttonClickListeners()
    {
        btn_j_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(StudentDetails.this, MainActivity.class));
            }
        });
        btn_j_save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {   String username = tv_j_username.getText().toString();
                String fname = et_j_fname.getText().toString().trim();
                String lname = et_j_lname.getText().toString().trim();
                String email = et_j_email.getText().toString().trim();
                String majorName = sp_j_major.getSelectedItem().toString();


                if (fname.isEmpty() || lname.isEmpty() || email.isEmpty() || et_j_age.getText().toString().isEmpty() || et_j_gpa.getText().toString().isEmpty())
                {
                    tv_j_Error.setVisibility(View.VISIBLE);
                    tv_j_Saved.setVisibility(View.INVISIBLE);
                }
                else
                {
                    tv_j_Error.setVisibility(View.INVISIBLE);
                    //all slots are filled
                    Integer age = Integer.parseInt(et_j_age.getText().toString());
                    Float gpa = Float.parseFloat(et_j_gpa.getText().toString());
                    int majorId = db.getMajorId(majorName);
                    User u = new User(username, fname, lname, email, age, gpa, majorId);
                    u.setMajorName(majorName);
                    db.updateUser(u);
                    SessionData.setSelectedUser(u);
                    tv_j_Saved.setVisibility(View.VISIBLE);

                }


            }
        });
    }
}