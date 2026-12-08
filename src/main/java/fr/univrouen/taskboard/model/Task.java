package fr.univrouen.taskboard.model;

import java.io.Serializable;
import java.time.LocalDate;

public class Task implements Serializable {

    public enum Status {
        TODO, DOING, DONE
    }

    private int id;
    private String name;
    private String description;
    private Status status;
    private LocalDate dueDate;

    public Task() {
    }

    public Task(int id, String name, String description, Status status, LocalDate dueDate) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.status = status;
        this.dueDate = dueDate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
}