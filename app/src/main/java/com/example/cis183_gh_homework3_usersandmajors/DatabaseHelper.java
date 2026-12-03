package com.example.cis183_gh_homework3_usersandmajors;

import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import java.util.ArrayList;

//===================================================
// Author : Gavin Harper
// Date   : 12/3/2026
// Desc   : This is my database helper, Whenever I need to use the database, I use this
//===================================================

public class DatabaseHelper extends SQLiteOpenHelper
{
    public DatabaseHelper(Context c)
    {
        super(c, database_name, null, 2);
    }
    private static final String database_name = "Directory.db";
    private static final String users_table_name = "Users";
    private static final String majors_table_name = "Majors";
    @Override
    public void onCreate(SQLiteDatabase db)
    {
        // users username is primary
        // majorname is primary, majorid is foreign

        //================================================
        //
        // HERE ARE MY TABLES FOR USER AND MAJOR
        //
        //================================================

        db.execSQL("CREATE TABLE " + majors_table_name + " (majorid integer primary key autoincrement not null, majorname varchar(50), majorprefix varchar(20));");
        db.execSQL("CREATE TABLE " + users_table_name + " (username varchar(50) primary key not null, fname varchar(50), lname varchar(50), email varchar(50), age integer, gpa float, majorid integer, foreign key (majorid) REFERENCES " + majors_table_name + " (majorid));");

        //db.execSQL("CREATE TABLE users (username varchar(50) PRIMARY KEY NOT NULL, " + "fname varchar(50), lname varchar(50), email varchar(50), age integer, " + "gpa float, majorid integer, " + "FOREIGN KEY(majorid) REFERENCES majors(majoridnum));");
        //db.execSQL("CREATE TABLE majors (majoridnum integer PRIMARY KEY AUTOINCREMENT NOT NULL, " +"majorname varchar(50), majorprefix varchar(20));");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion)
    {
        db.execSQL("DROP TABLE IF EXISTS " + users_table_name + ";");
        db.execSQL("DROP TABLE IF EXISTS " + majors_table_name + ";");

        onCreate(db);
    }
    //initalize all tables with dummy data
    public String getUserTableName()
    {
        return users_table_name;
    }
    public String getMajorsTableName()
    {
        return majors_table_name;
    }
    public void initAllTables()
    {
        initMajors();

        //will refill the users but we want to be able to have none
        //initUsers();

    }

    //this function will only be used once to add dummy data to my users table
    private void initUsers()
    {
        //this will do its own error checking
        //we only want to add the data if nothing is in the table
        //this ensures that theres no duplicates
        if (countRecordsFromTable(users_table_name) == 0)
        {
            //add the dummy data
            //get a writable version of the database
            //we need a writable version because we are going to write in the database
            SQLiteDatabase db = this.getWritableDatabase();

            //insert dummy data into the users table if there is nothing in the table
            //we do not want to do this more than once so it needs to be surrounded with the if
            //statement before

            db.execSQL("INSERT INTO " + users_table_name + " (username, fname, lname, email, age, gpa, majorid) VALUES ('GavinH','Gavin','Harper','gharper@monroeccc.edu',21,3.6,1);");
            db.execSQL("INSERT INTO " + users_table_name + " (username, fname, lname, email, age, gpa, majorid) VALUES ('JohnF','John','Fortnite','JohnFort@my.monroeccc.edu',50,4,2);");

            //close the database
            db.close();
        }

    }
    private void initMajors()
    {
        if (countRecordsFromTable(majors_table_name) == 0)
        {
            SQLiteDatabase db = this.getWritableDatabase();
            db.execSQL("INSERT INTO " + majors_table_name + "(majorname, majorprefix) VALUES ('Science','SCI')");
            db.execSQL("INSERT INTO " + majors_table_name + "(majorname, majorprefix) VALUES ('Math','MTH')");
            db.execSQL("INSERT INTO " + majors_table_name + "(majorname, majorprefix) VALUES ('English','ENG')");
            db.execSQL("INSERT INTO " + majors_table_name + "(majorname, majorprefix) VALUES ('ComputerScience','CompSci')");
            db.execSQL("INSERT INTO " + majors_table_name + "(majorname, majorprefix) VALUES ('PoliticalScience','POLISCI')");

            db.close();
        }
    }
    public int countRecordsFromTable(String tableName)
    {
        //get an instance of readable database
        //we only need readable because we are not adding anything to the database with this action
        SQLiteDatabase db = this.getReadableDatabase();

        //count the number of entries in the table that was passed to the function
        //this is a built in function
        int numRows = (int) DatabaseUtils.queryNumEntries(db, tableName);

        //whenever you open the database, you need to close it
        db.close();
        return numRows;
    }
    public ArrayList<User> getAllUsers()
    {
        ArrayList<User> listUsers = new ArrayList<>();
        String selectStatement = "SELECT username, fname, lname, email, age, gpa, " + users_table_name + ".majorid, majorname FROM " + users_table_name + " INNER JOIN " + majors_table_name + " ON " +users_table_name + ".majorid = " + majors_table_name + ".majorid;";
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectStatement, null);
        if (cursor.moveToFirst())
        {
            do
            {
                User u = new User();
                u.setUsername(cursor.getString(0));
                u.setFname(cursor.getString(1));
                u.setLname(cursor.getString(2));
                u.setEmail(cursor.getString(3));
                u.setAge(cursor.getInt(4));
                u.setGpa(cursor.getFloat(5));
                u.setMajorid(cursor.getInt(6));
                u.setMajorName(cursor.getString(7));
                listUsers.add(u);
            }
            while(cursor.moveToNext());
        }
        db.close();
        return listUsers;
    }
    public boolean majorExists(String name)
    {
        SQLiteDatabase db = this.getReadableDatabase();
        //COLLATE NO CASE I learned means to not care about capital letters
        // this will prevent duplicated like Math and math
        String checkMajorStatement = "SELECT count(majorid) FROM " + majors_table_name + " WHERE majorname = '" + name + "' COLLATE NOCASE;";
        Cursor cursor = db.rawQuery(checkMajorStatement, null);
        cursor.moveToFirst();
        int count = cursor.getInt(0);
        db.close();

        if(count != 0)
        {
            //there is a major with this name
            return true;
        }
        else {
            return false;
        }
    }
    public void addMajorToDB(Major m)
    {
        SQLiteDatabase db = this.getWritableDatabase();
        String insertMajor = "INSERT INTO " + majors_table_name + " (majorname, majorprefix) VALUES ('" + m.getMajorName() + "','" + m.getMajorPrefix() + "');";
        db.execSQL(insertMajor);
        db.close();
    }
    public ArrayList<String> getAllMajorNames()
    {
        ArrayList<String> majors = new ArrayList<>();
        String selectStatement = "SELECT majorname FROM " + majors_table_name + ";";
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectStatement, null);
        if (cursor.moveToFirst())
        {
            do
            {
                majors.add(cursor.getString(0));
            }
            while(cursor.moveToNext());
        }
        db.close();
        return majors;
    }

    public boolean usernameExists(String username)
    {
        SQLiteDatabase db = this.getReadableDatabase();
        String checkUserStatement = "SELECT count(username) FROM " + users_table_name + " WHERE username = '" + username + "' COLLATE NOCASE;";
        Cursor cursor = db.rawQuery(checkUserStatement, null);
        cursor.moveToFirst();
        int count = cursor.getInt(0);
        db.close();
        if(count == 1)
        {
            //username exists
            return true;
        }
        else
        {
            //username doesnt exist
            return false;
        }
    }
    public int getMajorId(String majorName)
    {
        SQLiteDatabase db = this.getReadableDatabase();
        String selectIdStatement = "SELECT majorid FROM " + majors_table_name + " WHERE majorname = '" + majorName + "';";
        Cursor cursor = db.rawQuery(selectIdStatement, null);
        cursor.moveToFirst();
        int id = cursor.getInt(0);
        db.close();
        return id;

    }
    public void addUserToDB(User u)
    {
        SQLiteDatabase db = this.getWritableDatabase();
        String insertUserStatement = "INSERT INTO " + users_table_name + " (username, fname, lname, email, age, gpa, majorid) VALUES ('" + u.getUsername() + "','" + u.getFname() + "','" + u.getLname() + "','" + u.getEmail() + "'," + u.getAge() + "," + u.getGpa() + "," + u.getMajorid() + ");";
        db.execSQL(insertUserStatement);
        db.close();
    }
    public void updateUser(User u)
    {
        //username, fname, lname, email, age, gpa, majorName
        String f = u.getFname();
        String l = u.getLname();
        String e = u.getEmail();
        Integer a = u.getAge();
        Float g = u.getGpa();
        Integer majorId = u.getMajorid();

        //UPDATE Users
        //SET fname = 'asdad', lname = 'afasd', email = 'asdasd'
        //WHERE username = this.username;

        SQLiteDatabase db = this.getWritableDatabase();
        String updateStatement = "UPDATE " + users_table_name + " SET fname = '" + f +"', lname = '" + l +"', email = '" + e + "', age = '" + a + "', gpa = '" + g + "', majorid = '" + majorId + "' WHERE username = '" + u.getUsername() + "';";
        db.execSQL(updateStatement);
        Cursor cursor = db.rawQuery("SELECT changes()", null);
        if (cursor.moveToFirst())
        {
            int rowsUpdated = cursor.getInt(0);
            Log.d("DB_UPDATE", "Rows updated: " + rowsUpdated);
        }
        cursor.close();
        db.close();

    }
    public void deleteUser(String username)
    {
        SQLiteDatabase db = this.getWritableDatabase();
        String DeleteStatement = "DELETE FROM Users WHERE username = '" + username + "';";
        db.execSQL(DeleteStatement);
        db.close();
    }
    public ArrayList<User> SearchStudent(String fname, String lname, String username, String major, float minGpa, float maxGpa)
    {
        ArrayList<User>  results = new ArrayList<>();

        // I Cannot do select * because its putting my information wrong
        //String selectStatement = "SELECT * FROM " + users_table_name + " INNER JOIN " + majors_table_name + " ON " + users_table_name + ".majorid = " + majors_table_name + ".majorid WHERE ";

        //this is much cleaner because I can see what info is at what spot
        String selectStatement = "SELECT username, fname, lname, email, age, gpa, " + users_table_name + ".majorid, majorname FROM " + users_table_name + " INNER JOIN " + majors_table_name + " ON " + users_table_name + ".majorid = " + majors_table_name + ".majorid WHERE ";
        if (fname.isEmpty())
        {
            selectStatement += "fname IS NOT NULL AND ";
        }
        else
        {
            selectStatement += "fname = '" + fname + "' AND ";
        }
        if(lname.isEmpty())
        {
            selectStatement += "lname IS NOT NULL AND ";
        }
        else
        {
            selectStatement += "lname = '" + lname + "' AND ";
        }
        if(username.isEmpty())
        {
            selectStatement += "username IS NOT NULL AND ";
        }
        else
        {
            selectStatement += "username = '" + username + "' AND ";
        }
        if(major.isEmpty())
        {
            selectStatement += "majorname IS NOT NULL AND ";
        }
        else
        {
            selectStatement += "majorname = '" + major + "' AND ";
        }

        selectStatement += "gpa >= " + minGpa + " AND gpa <= " + maxGpa + ";";
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectStatement, null);
        if (cursor.moveToFirst())
        {
            do
            {
                User u = new User();
                u.setUsername(cursor.getString(0));
                u.setFname(cursor.getString(1));
                u.setLname(cursor.getString(2));
                u.setEmail(cursor.getString(3));
                u.setAge(cursor.getInt(4));
                u.setGpa(cursor.getFloat(5));
                u.setMajorid(cursor.getInt(6));
                u.setMajorName(cursor.getString(7));
                results.add(u);
            }
            while(cursor.moveToNext());
        }
        db.close();
        return results;
    }

}
