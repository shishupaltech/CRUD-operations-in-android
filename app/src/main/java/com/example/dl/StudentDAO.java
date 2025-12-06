package com.example.dl;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.google.android.material.tabs.TabLayout;

public class StudentDAO {
    DatabaseHelper helper;
    public StudentDAO(Context context){
        helper  = new DatabaseHelper(context);
    }
    // insert data into table
    public  boolean insertData(String name,String course){
        SQLiteDatabase db = helper.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(DatabaseHelper.COL_NAME,name);

        long result = db.insert(
                DatabaseHelper.Table_Name,
                null,
                cv
        );
        return result != -1;
    }

    public Cursor getAllStudent(){
        SQLiteDatabase db = helper.getReadableDatabase();
        return db.rawQuery("SELECT * FROM "+ DatabaseHelper.Table_Name,null);
    }

    public boolean updateData(int id,String name,String course){
        SQLiteDatabase db = helper.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(DatabaseHelper.COL_NAME,name);
        cv.put(DatabaseHelper.COL_COURSE,course);
        int result = db.update(
                DatabaseHelper.Table_Name,
                cv,
                "id = ?",
                new String[]{String.valueOf(id)}
        );
        return result > 0;

    }
    public boolean deleteData(int id){
        SQLiteDatabase db = helper.getWritableDatabase();
        int result = db.delete(
                DatabaseHelper.Table_Name,
                "id=?",
                new String[]{String.valueOf(id)}

        );
        return result > 0;
    }


}
