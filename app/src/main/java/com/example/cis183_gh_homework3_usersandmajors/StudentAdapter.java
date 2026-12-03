package com.example.cis183_gh_homework3_usersandmajors;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;

import java.util.ArrayList;
import java.util.List;
//===================================================
// Author : Gavin Harper
// Date   : 12/3/2026
// Desc   : This is my StudentAdapter, it helps create the look of my Student_row list view
//===================================================
public class StudentAdapter extends ArrayAdapter<User>
{
    //constructor
    public StudentAdapter(Context c, ArrayList<User> users)
    {
        super(c, 0, users);
    }

    //fills in one row
    @Override
    public View getView(int position, View convertView, ViewGroup parent)
    {
        if (convertView == null)
        {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.student_row, parent, false);
        }

        User u = getItem(position);

        TextView tv_j_name = convertView.findViewById(R.id.tv_v_row_name);
        TextView tv_j_username = convertView.findViewById(R.id.tv_v_row_username);

        tv_j_name.setText(u.getFname() + " " + u.getLname());
        tv_j_username.setText(u.getUsername());

        return convertView;
    }
}
