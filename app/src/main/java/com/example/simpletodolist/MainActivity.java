package com.example.simpletodolist;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ArrayList<String> tasks = new ArrayList<>();
    ArrayList<String> completedTasks = new ArrayList<>();
    ArrayAdapter<String> tasksAdapter;
    ArrayAdapter<String> completedAdapter;

    int selectedTaskPosition = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText editTextTask = findViewById(R.id.editTextTask);
        Button buttonSave = findViewById(R.id.buttonSave);
        ListView listViewTasks = findViewById(R.id.listViewTasks);
        ListView listViewCompleted = findViewById(R.id.listViewCompleted);
        CheckBox checkBoxCompleted = findViewById(R.id.checkBoxCompleted);

        tasksAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, tasks);
        completedAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, completedTasks);

        listViewTasks.setAdapter(tasksAdapter);
        listViewCompleted.setAdapter(completedAdapter);

        buttonSave.setOnClickListener(v -> {
            String task = editTextTask.getText().toString();
            if (!task.isEmpty()) {
                tasks.add(task);
                tasksAdapter.notifyDataSetChanged();
                editTextTask.setText("");
            }
        });

        listViewTasks.setOnItemClickListener((parent, view, position, id) -> {
            selectedTaskPosition = position;
            String selectedTask = tasks.get(position);
            Toast.makeText(MainActivity.this, "Selected task: " + selectedTask, Toast.LENGTH_SHORT).show();
            checkBoxCompleted.setChecked(false);
        });

        checkBoxCompleted.setOnClickListener(v -> {
            if (checkBoxCompleted.isChecked()) {
                if (selectedTaskPosition != -1) {
                    String task = tasks.get(selectedTaskPosition);
                    completedTasks.add(task);
                    tasks.remove(selectedTaskPosition);
                    tasksAdapter.notifyDataSetChanged();
                    completedAdapter.notifyDataSetChanged();
                    selectedTaskPosition = -1;
                    checkBoxCompleted.setChecked(false);
                } else {
                    Toast.makeText(MainActivity.this, "Select a task first", Toast.LENGTH_SHORT).show();
                    checkBoxCompleted.setChecked(false);
                }
            }
        });
    }
}
