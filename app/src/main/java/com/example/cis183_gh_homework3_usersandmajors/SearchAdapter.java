package com.example.cis183_gh_homework3_usersandmajors;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;

import java.util.List;

//===================================================
// Author : Gavin Harper
// Date   : 12/3/2026
// Desc   : This is my search adapter, it helps create the view for my search_row list view
//===================================================

public class SearchAdapter extends ArrayAdapter<User>
{
    TextView tv_j_username;
    TextView tv_j_fname;
    TextView tv_j_lname;
    TextView tv_j_email;
    TextView tv_j_age;
    TextView tv_j_gpa;
    TextView tv_j_major;

    public SearchAdapter(Context c, List<User> users)
    {
        super(c,0,users);
    }
    @Override
    public View getView(int position, View convertView, ViewGroup parent)
    {
        if(convertView == null)
        {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.search_row, parent, false);
        }
        User u = getItem(position);

        tv_j_username = convertView.findViewById(R.id.tv_v_username_search);
        tv_j_fname = convertView.findViewById(R.id.tv_v_fname_search);
        tv_j_lname = convertView.findViewById(R.id.tv_v_lname_search);
        tv_j_email = convertView.findViewById(R.id.tv_v_email_search);
        tv_j_age = convertView.findViewById(R.id.tv_v_age_search);
        tv_j_gpa = convertView.findViewById(R.id.tv_v_gpa_search);
        tv_j_major = convertView.findViewById(R.id.tv_v_major_search);

        tv_j_username.setText(u.getUsername());
        tv_j_fname.setText(u.getFname());
        tv_j_lname.setText(u.getLname());
        tv_j_email.setText(u.getEmail());
        tv_j_age.setText(String.valueOf(u.getAge()));
        tv_j_gpa.setText(String.valueOf(u.getGpa()));
        tv_j_major.setText(u.getMajorName());

        return convertView;
    }
}
