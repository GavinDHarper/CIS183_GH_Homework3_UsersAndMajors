package com.example.cis183_gh_homework3_usersandmajors;

//===================================================
// Author : Gavin Harper
// Date   : 12/3/2026
// Desc   : User Class for my users
//===================================================
public class User
{
    private String username;
    private String fname;
    private String lname;
    private String email;
    private Integer age;
    private float gpa;
    private Integer majorid;

    //this holds the major name from the join
    private String majorName;



    public User()
    {

    }
    public User(String u, String f, String l, String e, Integer a, float g,Integer m)
    {
        username = u;
        fname = f;
        lname = l;
        email = e;
        age = a;
        gpa = g;
        majorid = m;
    }


    public String getUsername()
    {
        return username;
    }

    public void setUsername(String username)
    {
        this.username = username;
    }

    public String getFname()
    {
        return fname;
    }

    public void setFname(String fname)
    {
        this.fname = fname;
    }

    public String getLname()
    {
        return lname;
    }

    public void setLname(String lname)
    {
        this.lname = lname;
    }

    public String getEmail()
    {
        return email;
    }

    public void setEmail(String email)
    {
        this.email = email;
    }

    public Integer getAge()
    {
        return age;
    }

    public void setAge(Integer age)
    {
        this.age = age;
    }

    public float getGpa()
    {
        return gpa;
    }

    public void setGpa(float gpa)
    {
        this.gpa = gpa;
    }

    public Integer getMajorid()
    {
        return majorid;
    }

    public void setMajorid(Integer majorid)
    {
        this.majorid = majorid;
    }
    public String getMajorName()
    {
        return majorName;
    }
    public void setMajorName(String majorName)
    {
        this.majorName = majorName;
    }

}
