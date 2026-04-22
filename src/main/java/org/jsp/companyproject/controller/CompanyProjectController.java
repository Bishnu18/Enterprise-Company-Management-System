package org.jsp.companyproject.controller;

import java.util.Arrays;

import org.jsp.companyproject.dao.CompanyDao;
import org.jsp.companyproject.dto.*;

public class CompanyProjectController {

    public static void main(String[] args) {

        // 🔹 Create Objects
        Company company = new Company();
        company.setName("TCS");

        Department dept = new Department();
        dept.setName("IT");

        Employee emp = new Employee();
        emp.setName("Bishnu");

        Address address = new Address();
        address.setCity("Odisha");

        Laptop laptop = new Laptop();
        laptop.setBrand("Dell");

        Skill s1 = new Skill();
        s1.setName("Java");

        Skill s2 = new Skill();
        s2.setName("SQL");

        // 🔁 BIDIRECTIONAL MAPPING

        // Company ↔ Department
        dept.setCompany(company);
        company.setDepartments(Arrays.asList(dept));

        // Company ↔ Employee
        emp.setCompany(company);
        company.setEmployees(Arrays.asList(emp));

        // Department ↔ Employee (OneToOne)
        dept.setEmployee(emp);
        emp.setDepartment(dept);

        // Company ↔ Address
        address.setCompany(company);
        company.setAddress(address);

        // Employee ↔ Laptop
        laptop.setEmployee(emp);
        emp.setLaptop(laptop);

        // Employee ↔ Skill (ManyToMany)
        emp.setSkills(Arrays.asList(s1, s2));
        s1.setEmployees(Arrays.asList(emp));
        s2.setEmployees(Arrays.asList(emp));

        // 💾 Save (Cascade will handle everything)
        CompanyDao dao = new CompanyDao();
        dao.save(company);

        System.out.println("✅ Data Inserted Successfully");
    }
}