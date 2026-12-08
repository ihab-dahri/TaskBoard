package fr.univrouen.taskboard.model;
import java.time.LocalDate;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.faces.context.FacesContext;
import jakarta.servlet.ServletContext;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@ApplicationScoped
public class TaskRepository {

    private final Map<Integer, Task> tasks = new LinkedHashMap<>();
    private int nextId = 1;

    @PostConstruct
    public void init() {
        ServletContext context = (ServletContext) FacesContext.getCurrentInstance().getExternalContext().getContext();
        String path = context.getRealPath("/WEB-INF/tasks.txt");
        try {
            for (String line : Files.readAllLines(Path.of(path))) {
                String[] parts = line.split(",", -1);
                if (parts.length >= 4) {
                    int id = Integer.parseInt(parts[0].trim());
                    Task.Status status = Task.Status.valueOf(parts[3].trim());
                    LocalDate dueDate = null;
                    if (parts.length >= 5 && !parts[4].isBlank()) {
                        dueDate = LocalDate.parse(parts[4].trim());
                    }
                    tasks.put(id, new Task(id, parts[1].trim(), parts[2].trim(), status, dueDate));
                    nextId = Math.max(nextId, id + 1);
                }
            }
        } catch (IOException e) {
            System.out.println("Impossible de lire tasks.txt : " + e.getMessage());
        }
    }

    public List<Task> findAll() {
        return new ArrayList<>(tasks.values());
    }

    public Task findById(int id) {
        return tasks.get(id);
    }

    public List<Task> findByStatus(Task.Status status) {
        List<Task> result = new ArrayList<>();
        for (Task task : tasks.values()) {
            if (task.getStatus() == status) {
                result.add(task);
            }
        }
        return result;
    }

    public void add(Task task) {
        task.setId(nextId);
        tasks.put(nextId, task);
        nextId++;
    }

    public void update(Task task) {
        tasks.put(task.getId(), task);
    }

    public void delete(int id) {
        tasks.remove(id);
    }
}