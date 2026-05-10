package com.vti.hoc_spring.controller;

import com.vti.hoc_spring.entity.Department;
import com.vti.hoc_spring.form.DepartmentUpdateForm;
import com.vti.hoc_spring.service.IDepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DepartmentController {

    @Autowired
    private IDepartmentService departmentService;

    @GetMapping("api/v1/hello")
    public ResponseEntity<?> hello() {
        return new  ResponseEntity<>("Hello World", HttpStatus.OK);
    }

    // laasy ra ds department
    @GetMapping("api/v1/page/department")
    public ResponseEntity<?> findAllDepartments(@RequestParam(required = false) Integer id, @RequestParam(required = false) String name, Pageable pageable) {
        // laasy ra 1 ds department
        return new  ResponseEntity<>(departmentService.findAllDepartments(id, name,pageable), HttpStatus.OK);
    }

    // laasy ra ds department
    @GetMapping("api/v1/department")
    public ResponseEntity<?> findAllDepartments() {
        // laasy ra 1 ds department
        return new  ResponseEntity<>(departmentService.findAllDepartments(), HttpStatus.OK);
    }

    // tim kiem theo id
    @GetMapping("api/v1/department/{id}")
    public ResponseEntity<?> findById(@PathVariable Integer id) {
        // laasy ra 1 ds department
        return new  ResponseEntity<>(departmentService.findDepartmentById(id), HttpStatus.OK);
    }

    // tim kiem theo ten
    @GetMapping("api/v1/department/findByName/{name}")
    public ResponseEntity<?> findByName(@PathVariable String name) {
        // laasy ra 1 ds department
        return new  ResponseEntity<>(departmentService.findDepartmentByName(name), HttpStatus.OK);
    }

    // xóa theo id
    @DeleteMapping("api/v1/department/{id}")
    public ResponseEntity<?> deleteById(@PathVariable Integer id) {
        // xoa department
        departmentService.deleteById(id);
        return new  ResponseEntity<>("Xoa thanh cong", HttpStatus.OK);
    }

    // them department
    @PostMapping("api/v1/department")
    public ResponseEntity<?> create(@RequestBody Department department) {
        // xoa department
        departmentService.create(department);
        return new  ResponseEntity<>("Tao thanh cong", HttpStatus.OK);
    }

    // them department theo id
    @PutMapping("api/v1/department")
    public ResponseEntity<?> update(@RequestBody DepartmentUpdateForm updateForm) {
        // xoa department
        departmentService.update(updateForm);
        return new  ResponseEntity<>("Update thanh cong", HttpStatus.OK);
    }






















}
