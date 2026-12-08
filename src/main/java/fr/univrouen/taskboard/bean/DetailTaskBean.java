package fr.univrouen.taskboard.bean;
import java.time.LocalDate;
import fr.univrouen.taskboard.model.Task;
import fr.univrouen.taskboard.model.TaskRepository;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.io.Serializable;

@Named("detailedTask")
@ViewScoped
public class DetailTaskBean implements Serializable {

    @Inject
    private TaskRepository taskRepository;

    private Integer id;
    private boolean found;

    @NotBlank(message = "Le nom est obligatoire.")
    @Size(max = 50, message = "Le nom ne doit pas dépasser 50 caractères.")
    private String name;

    @NotBlank(message = "La description est obligatoire.")
    @Size(max = 300, message = "La description ne doit pas dépasser 300 caractères.")
    private String description;

    @NotNull(message = "Le statut est obligatoire.")
    private Task.Status status;
    private LocalDate dueDate;

    public void onload() {
        Task task = id == null ? null : taskRepository.findById(id);
        if (task == null) {
            found = false;
            return;
        }
        found = true;
        name = task.getName();
        description = task.getDescription();
        status = task.getStatus();
        dueDate = task.getDueDate();
    }

       public String update() {
        taskRepository.update(new Task(id, name.trim(), description.trim(), status, dueDate));
        return "tasks?faces-redirect=true";
    }

    public String delete() {
        taskRepository.delete(id);
        return "tasks?faces-redirect=true";
    }

    public Task.Status[] getStatuses() {
        return Task.Status.values();
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public boolean isFound() {
        return found;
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

    public Task.Status getStatus() {
        return status;
    }

    public void setStatus(Task.Status status) {
        this.status = status;
    }
        public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
}