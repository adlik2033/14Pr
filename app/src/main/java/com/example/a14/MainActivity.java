package com.example.a14;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import android.view.View;

public class MainActivity extends AppCompatActivity {

    User user = new User("undefinded", 0, "undefinded");
    final static String userVariableKey = "USER_VARIABLE";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }


    @Override
    protected void onSaveInstanceState(Bundle outState){
        outState.putSerializable(userVariableKey, user);
        super.onSaveInstanceState(outState);
    }

    @Override
    protected void onRestoreInstanceState(Bundle savedInstanceState){
        super.onRestoreInstanceState(savedInstanceState);

        user = (User) savedInstanceState.getSerializable(userVariableKey);
        TextView dataView = findViewById(R.id.dataView);
        dataView.setText("Name:" + user.getName() + ", Age:" + user.getAge() + ", Work:" + user.getWork());
    }

    public void SaveData(View view){
        EditText nameBox = findViewById(R.id.nameBox);
        EditText ageBox = findViewById(R.id.yearBox);
        EditText workBox = findViewById(R.id.workBox);

        String name = nameBox.getText().toString();
        String work = workBox.getText().toString();

        int age = 0;

        try{
            age = Integer.parseInt(ageBox.getText().toString());
        }
        catch(NumberFormatException ex) {}
        user = new User(name, age, work);
    }

    public void GetData(View view){
        TextView dataView = findViewById(R.id.dataView);
        dataView.setText("Name:" + user.getName() + ", Age:" + user.getAge() + ", Work:" + user.getWork());
    }
}