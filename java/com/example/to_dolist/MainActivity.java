package com.example.to_dolist;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    EditText editTask;
    Button btnAdd;
    RecyclerView recyclerView;
    DBHelper dbHelper;
    ArrayList<Task> taskList;
    TaskAdapter taskAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTask = findViewById(R.id.editTask);
        btnAdd = findViewById(R.id.btnAdd);
        recyclerView = findViewById(R.id.recyclerView);

        dbHelper = new DBHelper(this);
        taskList = dbHelper.getAllTasks();
        taskAdapter = new TaskAdapter(this,  taskList, dbHelper);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(taskAdapter);

        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String taskName = editTask.getText().toString().trim();
                if (!taskName.isEmpty()) {
                    dbHelper.insertTask(taskName);
                    taskList.clear();
                    taskList.addAll(dbHelper.getAllTasks());
                    taskAdapter.notifyDataSetChanged();
                    editTask.setText("");
                }
            }
        });
    }
}
