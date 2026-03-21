package com.robinmejo.TasksApp.repo;

import com.robinmejo.TasksApp.entity.Task;
import com.robinmejo.TasksApp.entity.User;
import com.robinmejo.TasksApp.enums.Priority;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository  extends JpaRepository<Task,Long> {
    List<Task> findByUser(User user, Sort sort);
    List<Task> findByCompleted(Boolean completed, User user);
    List<Task> findByPriority(Priority priority, User user, Sort sort);

}
