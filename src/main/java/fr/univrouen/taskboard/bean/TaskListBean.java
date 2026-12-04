package fr.univrouen.taskboard.bean;

import fr.univrouen.taskboard.model.Task;
import fr.univrouen.taskboard.model.TaskRepository;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.util.List;

@Named("taskList")
@RequestScoped
public class TaskListBean {

    @Inject
    private TaskRepository taskRepository;

    public List<Task> getTodoTasks() {
        return taskRepository.findByStatus(Task.Status.TODO);
    }

    public List<Task> getDoingTasks() {
        return taskRepository.findByStatus(Task.Status.DOING);
    }

    public List<Task> getDoneTasks() {
        return taskRepository.findByStatus(Task.Status.DONE);
    }
}