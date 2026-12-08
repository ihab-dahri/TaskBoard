package fr.univrouen.taskboard.bean;

import fr.univrouen.taskboard.model.Task;
import fr.univrouen.taskboard.model.TaskRepository;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

@Named("newTask")
@RequestScoped
public class NewTaskBean {

    @Inject
    private TaskRepository taskRepository;

    @NotBlank(message = "Le nom est obligatoire.")
    @Size(max = 50, message = "Le nom ne doit pas dépasser 50 caractères.")
    private String name;

    @NotBlank(message = "La description est obligatoire.")
    @Size(max = 300, message = "La description ne doit pas dépasser 300 caractères.")
    private String description;

    @NotNull(message = "Le statut est obligatoire.")
    private Task.Status status = Task.Status.TODO;

    private LocalDate dueDate;

    public String create() {
        taskRepository.add(new Task(0, name.trim(), description.trim(), status, dueDate));
        return "tasks?faces-redirect=true";
    }

    public void validateDueDate(FacesContext context, UIComponent component, Object value) {
        LocalDate date = (LocalDate) value;
        if (date != null && date.isBefore(LocalDate.now())) {
            ((UIInput) component).setValid(false);
            FacesMessage message = new FacesMessage("La date d'échéance ne peut pas être déjà passée.");
            context.addMessage(component.getClientId(context), message);
        }
    }

    public Task.Status[] getStatuses() {
        return Task.Status.values();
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