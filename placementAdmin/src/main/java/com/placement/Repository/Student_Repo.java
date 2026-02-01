package com.placement.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.placement.Entity.Student_Entity;

public interface Student_Repo extends JpaRepository<Student_Entity, Long> {
}
