package com.example.bai_tap_recyclerview;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    MyAdapter adapter;
    List<User> userList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        userList = new ArrayList<>();
        String[] names = {"Zeran", "Steve", "Natasha", "Rock", "Imtiaj", "Sajib", "Muntasir", "Josh", "Scarlett", "Peter"};
        Random r = new Random();

        for (String name : names) {
            userList.add(new User(name, 10 + r.nextInt(100)));
        }

        adapter = new MyAdapter(this, userList);
        recyclerView.setAdapter(adapter);
    }
}