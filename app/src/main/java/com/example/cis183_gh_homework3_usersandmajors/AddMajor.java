package com.example.cis183_gh_homework3_usersandmajors;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

//===================================================
// Author : Gavin Harper
// Date   : 12/3/2026
// Desc   : AddMajor will make majors for me and put them in the table
//          using DatabaseHelper
//===================================================

public class AddMajor extends AppCompatActivity {

    Button btn_j_Back_Majors;
    Button btn_j_AddMajor_Majors;

    EditText et_j_Prefix_Majors;
    EditText et_j_ClassName_Majors;
    TextView tv_j_Error_Majors;
    TextView tv_j_ExistsError_Majors;
    DatabaseHelper db;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_major);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        btn_j_AddMajor_Majors = findViewById(R.id.btn_v_AddMajor_Majors);
        btn_j_Back_Majors = findViewById(R.id.btn_v_Back_Majors);
        et_j_ClassName_Majors = findViewById(R.id.et_v_ClassName_Majors);
        et_j_Prefix_Majors = findViewById(R.id.et_v_Prefix_Majors);
        tv_j_Error_Majors = findViewById(R.id.tv_v_Error_Majors);
        tv_j_ExistsError_Majors = findViewById(R.id.tv_v_ExistsError_Majors);
        db = new DatabaseHelper(this);

        SetButtonOnClickListeners();
    }

    private void SetButtonOnClickListeners()
    {
        btn_j_Back_Majors.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                //turn my error off
                tv_j_Error_Majors.setVisibility(View.INVISIBLE);
                startActivity(new Intent(AddMajor.this, MainActivity.class));
            }
        });
        btn_j_AddMajor_Majors.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                // .trim helps with stopping duplicates by getting rid of extra space on the end
                // so instead of (Math ) it will be (Math)
                String name = et_j_ClassName_Majors.getText().toString().trim();
                String prefix = et_j_Prefix_Majors.getText().toString().trim();
                //if i have a name, prefix, and my major doesnt already exist
                if (!name.isEmpty() && !prefix.isEmpty() && !db.majorExists(name))
                {
                    Major m = new Major(name, prefix);
                    db.addMajorToDB(m);

                    //clear the boxes if they want to add another
                    et_j_ClassName_Majors.setText("");
                    et_j_Prefix_Majors.setText("");
                    tv_j_Error_Majors.setVisibility(View.INVISIBLE);
                    tv_j_ExistsError_Majors.setVisibility(View.INVISIBLE);
                }
                else if (!name.isEmpty() && !prefix.isEmpty() && db.majorExists(name))
                {
                    //They filled into the fields but the name already exists
                    tv_j_Error_Majors.setVisibility(View.INVISIBLE);
                    tv_j_ExistsError_Majors.setVisibility(View.VISIBLE);
                }
                else
                {
                    tv_j_ExistsError_Majors.setVisibility(View.INVISIBLE);
                    tv_j_Error_Majors.setVisibility(View.VISIBLE);
                }

            }
        });
    }
}