package com.example.stask;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class AddEditTaskActivity extends AppCompatActivity {

    EditText title, desc, date;
    TaskStorage storage;
    private Task editingTask;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_edit_task);

        title = findViewById(R.id.edtTitle);
        desc = findViewById(R.id.edtDesc);
        date = findViewById(R.id.edtDate);
        Button btnSave = findViewById(R.id.btnSave);

        storage = new TaskStorage(this);

        if (getIntent().hasExtra("task")) {
            editingTask = (Task) getIntent().getSerializableExtra("task");
            if (editingTask != null) {
                title.setText(editingTask.getTitle());
                desc.setText(editingTask.getDescription());
                date.setText(editingTask.getDueDate());
                setTitle("Sửa công việc");
            }
        } else {
            setTitle("Thêm công việc");
        }

        btnSave.setOnClickListener(v -> saveTask());

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void saveTask() {
        String titleStr = title.getText().toString().trim();
        String descStr = desc.getText().toString().trim();
        String dateStr = date.getText().toString().trim();

        if (titleStr.isEmpty()) {
            title.setError("Vui lòng nhập tên công việc");
            title.requestFocus();
            return;
        }

        if (descStr.isEmpty()) {
            desc.setError("Vui lòng nhập mô tả");
            desc.requestFocus();
            return;
        }

        if (dateStr.isEmpty()) {
            date.setError("Vui lòng nhập ngày hết hạn");
            date.requestFocus();
            return;
        }

        ArrayList<Task> tasks = storage.loadTasks();

        if (editingTask != null) {
            editingTask.setTitle(titleStr);
            editingTask.setDescription(descStr);
            editingTask.setDueDate(dateStr);
            Toast.makeText(this, "Cập nhật thành công!", Toast.LENGTH_SHORT).show();
        } else {
            tasks.add(new Task(titleStr, descStr, dateStr));
            Toast.makeText(this, "Thêm thành công!", Toast.LENGTH_SHORT).show();
        }

        storage.saveTasks(tasks);

        setResult(RESULT_OK);
        finish();
    }
}
