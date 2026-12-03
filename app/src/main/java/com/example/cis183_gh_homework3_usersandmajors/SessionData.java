package com.example.cis183_gh_homework3_usersandmajors;
//===================================================
// Author : Gavin Harper
// Date   : 12/3/2026
// Desc   : Sessiondata is only used when I am clicking the mainpage listview to get to the details page
//===================================================
public class SessionData
{
    //this will be used for storing the user that is tapped on in the main list view
    private static User selectedUser;
    public static User getSelectedUser()
    {
        return selectedUser;
    }
    public static void setSelectedUser(User u)
    {
        selectedUser = u;
    }
}
