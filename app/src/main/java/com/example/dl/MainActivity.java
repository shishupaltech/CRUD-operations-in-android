package com.example.dl;

import android.database.Cursor;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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
        StudentDAO dao = new StudentDAO(this);

        dao.insertData("pinki","mca");
        dao.deleteData(10);
        dao.updateData(10,"pinki","Mca");
        dao.updateData(11,"pawan","Mca");
        dao.updateData(12,"Deepak","Mca");

        Cursor cursor = dao.getAllStudent();

        while (cursor.moveToNext()) {

            int id = cursor.getInt(0);
            String name = cursor.getString(1);
            String course = cursor.getString(2);

            Log.d("STUDENT","ID: " + id + " Name: " + name + " Course: " + course);
        }
        cursor.close();
    }
}