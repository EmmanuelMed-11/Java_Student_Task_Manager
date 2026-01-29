package com.github.emmanuelmed11.taskmanager;

public class Main {
    public static void main(String[] args) {
        Task task = new Task();
        TaskManager manager = new TaskManager();
        FileHandler io = new FileHandler();

        task.print();
        manager.print();
        io.print();
    }
}
