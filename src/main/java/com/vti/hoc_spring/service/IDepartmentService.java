package com.vti.hoc_spring.service;

import com.vti.hoc_spring.entity.Department;
import com.vti.hoc_spring.form.DepartmentUpdateForm;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IDepartmentService {
    Page<Department> findAllDepartments(Integer id, String name, Pageable pageable);

    List<Department> findAllDepartments();

    Department findDepartmentById(Integer id);

    Department findDepartmentByName(String name);

    void deleteById(Integer id);

    void create(Department department);

    void update(DepartmentUpdateForm updateForm);
}
