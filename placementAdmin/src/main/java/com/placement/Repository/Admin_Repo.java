package com.placement.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.placement.Entity.Admin_Entity;

public interface Admin_Repo extends JpaRepository<Admin_Entity, Long> {
}

