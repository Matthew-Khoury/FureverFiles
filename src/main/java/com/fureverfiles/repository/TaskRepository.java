package com.fureverfiles.repository;

import com.fureverfiles.model.Task;
import com.fureverfiles.repository.custom.TaskRepositoryCustom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository extends JpaRepository<Task, String>, TaskRepositoryCustom {
}
