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
// Desc   : Add students adds students to the db table using database helper
//===================================================
public class AddStudent extends AppCompatActivity {

    EditText et_j_Username_reg;
    EditText et_j_Fname_reg;
    EditText et_j_Lname_reg;
    EditText et_j_Email_reg;
    EditText et_j_Age_reg;
    EditText et_j_GPA_reg;

    Spinner sp_j_Major_reg;

    Button btn_j_GoBack_reg;
    Button btn_j_AddStudent_reg;
    TextView tv_j_Error_reg;
    TextView tv_j_UserExistsError_reg;
    DatabaseHelper db;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_student);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        et_j_Username_reg = findViewById(R.id.et_v_Username_reg);
        et_j_Fname_reg = findViewById(R.id.et_v_Fname_reg);
        et_j_Lname_reg = findViewById(R.id.et_v_Lname_reg);
        et_j_Email_reg = findViewById(R.id.et_v_Email_reg);
        et_j_Age_reg = findViewById(R.id.et_v_Age_reg);
        et_j_GPA_reg = findViewById(R.id.et_v_GPA_reg);
        sp_j_Major_reg = findViewById(R.id.sp_v_Major_reg);
        btn_j_AddStudent_reg = findViewById(R.id.btn_v_AddStudent_reg);
        btn_j_GoBack_reg = findViewById(R.id.btn_v_GoBack_reg);
        tv_j_Error_reg = findViewById(R.id.tv_v_Error_reg);
        tv_j_UserExistsError_reg = findViewById(R.id.tv_v_UserExistsError_reg);

        db = new DatabaseHelper(this);



        ButtonClickListeners();
        fillMajorSpinner();

    }

    private void ButtonClickListeners()
    {
        btn_j_AddStudent_reg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                String username = et_j_Username_reg.getText().toString().trim();
                String fname = et_j_Fname_reg.getText().toString().trim();
                String lname = et_j_Lname_reg.getText().toString().trim();
                String email = et_j_Email_reg.getText().toString().trim();
                String age = et_j_Age_reg.getText().toString().trim();
                String gpa = et_j_GPA_reg.getText().toString().trim();

                tv_j_Error_reg.setVisibility(View.INVISIBLE);
                tv_j_UserExistsError_reg.setVisibility(View.INVISIBLE);

                if (username.isEmpty() || fname.isEmpty() || lname.isEmpty() || email.isEmpty() || age.isEmpty() || gpa.isEmpty())
                {
                    tv_j_Error_reg.setVisibility(View.VISIBLE);
                }
                else if (db.usernameExists(username))
                {
                    tv_j_UserExistsError_reg.setVisibility(View.VISIBLE);
                }
                else
                {
                 //Username is good and all slots are filled
                 String major = sp_j_Major_reg.getSelectedItem().toString();
                 int majorId = db.getMajorId(major);
                 User u = new User(username, fname, lname, email, Integer.parseInt(age), Float.parseFloat(gpa), majorId);
                 db.addUserToDB(u);
                 et_j_Username_reg.setText("");
                 et_j_Fname_reg.setText("");
                 et_j_Lname_reg.setText("");
                 et_j_Email_reg.setText("");
                 et_j_Age_reg.setText("");
                 et_j_GPA_reg.setText("");
                 sp_j_Major_reg.setSelection(0);
                }

            }
        });
        btn_j_GoBack_reg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {

                startActivity(new Intent(AddStudent.this, MainActivity.class));
            }
        });
    }
    private void fillMajorSpinner()
    {
        DatabaseHelper db = new DatabaseHelper(this);
        //get me my major names and store them to display
        ArrayList<String> majors = db.getAllMajorNames();

        //I learned that android.R.layout is a number. Android Studio assigns an ID number
        //to each layout. Using this, we can use this layout for our spinner
        int rowDisplay = android.R.layout.simple_spinner_dropdown_item;
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, rowDisplay, majors);
        sp_j_Major_reg.setAdapter(adapter);
    }
}