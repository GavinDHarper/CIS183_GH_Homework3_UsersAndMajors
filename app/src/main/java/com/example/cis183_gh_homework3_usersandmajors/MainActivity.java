package com.example.cis183_gh_homework3_usersandmajors;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

//===================================================
// Author : Gavin Harper
// Date   : 12/3/2026
// Desc   : This is my main activity, I start on this page.
//          From this page I can go to create a user, create a major, find details of a student
//          and go to filter students
//===================================================
public class MainActivity extends AppCompatActivity {

    DatabaseHelper dbHelper;
    Button btn_j_addStudent;
    Button btn_j_addMajor;
    Button btn_j_findStudent;
    ListView lv_j_listOfStudents;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        dbHelper = new DatabaseHelper(this);
        btn_j_addStudent = findViewById(R.id.btn_v_addStudent);
        btn_j_addMajor = findViewById(R.id.btn_v_addMajor);
        btn_j_findStudent = findViewById(R.id.btn_v_FindStudent);
        lv_j_listOfStudents = findViewById(R.id.lv_v_listOfStudents);

        dbHelper.initAllTables();

        lv_j_listOfStudents.setAdapter(new StudentAdapter(this, dbHelper.getAllUsers()));
        Log.d("List size: ", dbHelper.getAllUsers().size() + "");

        checkTableRecordCount();
        setListViewListeners();
        setButtonClickListeners();

    }
    private void checkTableRecordCount()
    {
        Log.d("User Record Count: ", dbHelper.countRecordsFromTable(dbHelper.getUserTableName()) + "");
        Log.d("Major Record Count: ", dbHelper.countRecordsFromTable(dbHelper.getMajorsTableName()) + "");
    }

    private void setListViewListeners()
    {
        lv_j_listOfStudents.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id)
            {
                //bring to other page for viewing
                //This makes it so that when a row is selected, it calls the item in that position
                //as a User, we then give that to SessionData, make it the user we are changing
                //and then brings us to the Details
                User u = (User) parent.getItemAtPosition(position);
                SessionData.setSelectedUser(u);
                startActivity(new Intent(MainActivity.this, StudentDetails.class));
            }
        });
        lv_j_listOfStudents.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id)
            {
                //get my adapter for my listview
                StudentAdapter adapter = (StudentAdapter) lv_j_listOfStudents.getAdapter();
                //get my user
                User selectedUser = adapter.getItem(position);
                //get that users username
                String username = selectedUser.getUsername();
                //delete that user based on the username (primary key)
                dbHelper.deleteUser(username);

                //I learned that I need to clear the adapter
                //doing this removed the user that was store in the adapter
                adapter.clear();
                //get all of the users that are in my database and add
                //them back into the listView
                adapter.addAll(dbHelper.getAllUsers());

                //The list view changed, redo the list
                adapter.notifyDataSetChanged();

                return true;
            }
        });
    }
    private void setButtonClickListeners()
    {
        btn_j_addStudent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                startActivity(new Intent(MainActivity.this,AddStudent.class));
            }
        });
        btn_j_addMajor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                startActivity(new Intent(MainActivity.this, AddMajor.class));
            }
        });
        btn_j_findStudent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                startActivity(new Intent(MainActivity.this, FindStudent.class));
            }
        });

    }
}