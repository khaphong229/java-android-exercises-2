package com.example.stask;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.function.Consumer;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {

    private ArrayList<Task> taskList;
    private final Consumer<Task> onItemClick;
    private final Consumer<Task> onDeleteClick;

    public TaskAdapter(ArrayList<Task> taskList, Consumer<Task> onItemClick, Consumer<Task> onDeleteClick) {
        this.taskList = taskList;
        this.onItemClick = onItemClick;
        this.onDeleteClick = onDeleteClick;
    }

    public void updateList(ArrayList<Task> newList) {
        this.taskList = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_task, parent, false);
        return new TaskViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
        Task task = taskList.get(position);
        holder.bind(task, onItemClick, onDeleteClick);
    }

    @Override
    public int getItemCount() {
        return taskList.size();
    }

    static class TaskViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvDescription, tvDueDate;
        ImageButton btnDelete;

        public TaskViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvDescription = itemView.findViewById(R.id.tvDescription);
            tvDueDate = itemView.findViewById(R.id.tvDueDate);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }

        public void bind(Task task, Consumer<Task> onClick, Consumer<Task> onDelete) {
            tvTitle.setText(task.getTitle());
            tvDescription.setText(task.getDescription());
            tvDueDate.setText("Hạn: " + task.getDueDate());

            itemView.setOnClickListener(v -> onClick.accept(task));
            btnDelete.setOnClickListener(v -> onDelete.accept(task));
        }
    }
}
