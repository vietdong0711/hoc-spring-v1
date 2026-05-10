package com.vti.hoc_spring.specification;

import com.vti.hoc_spring.entity.Department;
import org.springframework.data.jpa.domain.Specification;

public class DepartmentSpecification {

    public static Specification<Department> hasName(String departmentName) {
        return (root, query, criteriaBuilder)
                -> criteriaBuilder.like(root.get("departmentName"), "%" + departmentName + "%");
                    //departmentName like '%abc%'

//        return (root, query, criteriaBuilder)
//                -> criteriaBuilder.equal(root.get("departmentName"), departmentName);
                    //departmentName = 'abc'
    }

    public static Specification<Department> hasID(int id) {
        return (root, query, criteriaBuilder)
                -> criteriaBuilder.equal(root.get("id"), id);
                    //                  department.id = idSearch
                    //departmentID = 1
    }
}
