package com.example.cis183_gh_homework3_usersandmajors;



//===================================================
// Author : Gavin Harper
// Date   : 12/3/2026
// Desc   : Majors class, I used this once because I forgot about it
//===================================================
public class Major
{
    private int majorId;
    private String majorName;
    private String majorPrefix;

    public Major()
    {

    }
    public Major(String n, String p)
    {
        majorName = n;
        majorPrefix = p;
    }

    public String getMajorPrefix() {
        return majorPrefix;
    }

    public void setMajorPrefix(String majorPrefix) {
        this.majorPrefix = majorPrefix;
    }

    public String getMajorName() {
        return majorName;
    }

    public void setMajorName(String majorName) {
        this.majorName = majorName;
    }

    public int getMajorId() {
        return majorId;
    }

    public void setMajorId(int majorId) {
        this.majorId = majorId;
    }
}
