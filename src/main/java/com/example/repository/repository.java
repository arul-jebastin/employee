package com.example.repository;

import com.example.employee.employee;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface repository extends JpaRepository<employee, Long> {

    @Modifying
    @Transactional
    @Query(value = "ALTER TABLE employee AUTO_INCREMENT = 1", nativeQuery = true)
    void resetAutoIncrement();
}