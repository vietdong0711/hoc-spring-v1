package com.vti.hoc_spring.service.impl;

import com.vti.hoc_spring.entity.Department;
import com.vti.hoc_spring.form.DepartmentUpdateForm;
import com.vti.hoc_spring.repository.IDepartmentRepository;
import com.vti.hoc_spring.service.IDepartmentService;
import com.vti.hoc_spring.specification.DepartmentSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class DepartmentService implements IDepartmentService {

    @Autowired
    private IDepartmentRepository departmentRepository;// = new ()

    @Override
    public Page<Department> findAllDepartments(Integer id, String name, Pageable pageable) {
        // logic tìm kiếm
        // specification + đi cùng findALL
        Specification<Department> where = Specification.allOf();// select * from department where 1=1; = select * from department;

        if (Objects.nonNull(id)) {//id != null
            where = where.and(DepartmentSpecification.hasID(id));// and id = ?
        }

        if (Objects.nonNull(name)) {//id != null
            where = where.and(DepartmentSpecification.hasName(name));// and name = ?
        }
        // select * from department where 1=1 and id = ? and name like '%?%'

        Page<Department> departmentPage = departmentRepository.findAll(where, pageable);
        return departmentPage;
    }

    // trong sql
    // tìm kiếm tên phòng ban có chữ a
    //select * from department where name like '%a%'
    //findAll()                                 select * from department
    // findByNameLike()                         select * from department where name like '%a%'
    // findByNameLikeAndAddress                 select * from department where name like '%a%' and address like 'abc'
    // findByNameLikeAndAddressAndCreateDate    select * from department where name like '%a%'  and  address like 'abc'  and  create = ...
    //  findByNameLikeAndCreateDate             select * from department where ...
    //  findByAddressAndCreateDate              select * from department where...
    // findByAddress                            select * from department where...

    @Override
    public List<Department> findAllDepartments() {
        return departmentRepository.findAll();
    }

    @Override
    public Department findDepartmentById(Integer id) {
        return departmentRepository.findById(id).get();
    }

    @Override
    public Department findDepartmentByName(String name) {
        return departmentRepository.findByDepartmentName(name);
    }

    @Override
    public void deleteById(Integer id) {
        departmentRepository.deleteById(id);
    }

    @Override
    public void create(Department department) {
        departmentRepository.save(department);

    }

    @Override
    public void update(DepartmentUpdateForm  updateForm) {
        // id có tồn tại ko
        Optional<Department> optionalDepartment = departmentRepository.findById(updateForm.getId());
        if (optionalDepartment.isEmpty()) {
            //throw  ....
        }
        Department department = optionalDepartment.get();

        // tên đã tồn tại chưa
        // 1,  abc
        // - khác abc   -> xyz
        //  tên sau khi update vẫn là abc   existByName ko dùng dc

        // chuyển từ form  về entity
        department.setDepartmentName(updateForm.getDepartmentName());
        // lưu lại
        departmentRepository.save(department);
    }
}
