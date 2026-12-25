package com.lamrin.SBDemoJpa.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.lamrin.SBDemoJpa.entity.Employee;
import com.lamrin.SBDemoJpa.repository.EmployeeRepository;

@RestController
@RequestMapping("/emp")
public class EmployeeController {

    @Autowired
    private EmployeeRepository repository;

    @GetMapping("/all")
    public List<Employee> getEmployees() {
        return repository.getEmployees();
    }
    @GetMapping("/{id}")
    public Employee getEmployee(@PathVariable Long id) {
        return repository.getEmployee(id);
    }

    @GetMapping("/dept")
    public List<Employee> getEmpByDept(
            @RequestParam String deptname) {
        return repository.getEmpByDept(deptname);
    }

    @GetMapping("/above-salary")
    public List<Employee> getEmpAboveSalary(
            @RequestParam int amount) {
        return repository.getEmpAboveSalary(amount);
    }

    @GetMapping("/search")
    public List<Employee> searchByName(
            @RequestParam String name) {
        return repository.searchByName(name);
    }

    @GetMapping("/highest-salary")
    public Integer getHighestSalary() {
        return repository.getHighestSalary();
    }

    @GetMapping("/lowest-salary")
    public Integer getLowestSalary() {
        return repository.getLowestSalary();
    }

    @GetMapping("/total-salary")
    public Long getTotalSalary() {
        return repository.getTotalSalary();
    }

    @GetMapping("/salary-range")
    public List<Employee> getBySalaryRange(
            @RequestParam int start,
            @RequestParam int end) {
        return repository.findBySalaryBetween(start, end);
    }

    @GetMapping("/find")
    public Employee findByNameAndSalary(
            @RequestParam String name,
            @RequestParam int salary) {
        return repository.findByNameAndSalary(name, salary);
    }

    @GetMapping("/and")
    public List<Employee> findByNameAndDept(
            @RequestParam String name,
            @RequestParam String dept) {
        return repository.findByNameAndDept(name, dept);
    }

    @GetMapping("/or")
    public List<Employee> findByNameOrDept(
            @RequestParam String name,
            @RequestParam String dept) {
        return repository.findByNameOrDept(name, dept);
    }

    @GetMapping("/greater-than")
    public List<Employee> findBySalaryGreaterThan(
            @RequestParam int salary) {
        return repository.findBySalaryGreaterThan(salary);
    }

    @GetMapping("/less-than")
    public List<Employee> findBySalaryLessThan(
            @RequestParam int salary) {
        return repository.findBySalaryLessThan(salary);
    }

    @GetMapping("/like")
    public List<Employee> findByNameLike(
            @RequestParam String pattern) {
        return repository.findByNameLike(pattern);
    }

    @GetMapping("/containing")
    public List<Employee> findByNameContaining(
            @RequestParam String keyword) {
        return repository.findByNameContaining(keyword);
    }

    @GetMapping("/starting-with")
    public List<Employee> findByNameStartingWith(
            @RequestParam String prefix) {
        return repository.findByNameStartingWith(prefix);
    }

    @GetMapping("/sort")
    public List<Employee> sortBySalary() {
        return repository.findAllByOrderBySalaryDesc();
    }

    @GetMapping("/sort-by-salary")
    public List<Employee> sortBySpecificSalary(
            @RequestParam int salary) {
        return repository.findBySalaryOrderBySalaryDesc(salary);
    }
}
