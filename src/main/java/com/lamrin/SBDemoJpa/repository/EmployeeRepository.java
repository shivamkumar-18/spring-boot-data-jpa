package com.lamrin.SBDemoJpa.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.lamrin.SBDemoJpa.entity.Employee;

@Repository
public interface EmployeeRepository
        extends JpaRepository<Employee, Long> {

    @Query("SELECT e FROM Employee e")
    List<Employee> getEmployees();

    @Query("SELECT e FROM Employee e WHERE e.id = :id")
    Employee getEmployee(@Param("id") Long id);

    @Query("SELECT e FROM Employee e WHERE e.dept = :dept")
    List<Employee> getEmpByDept(@Param("dept") String dept);

    @Query("SELECT e FROM Employee e WHERE e.salary > :amount")
    List<Employee> getEmpAboveSalary(@Param("amount") int amount);

    @Query("SELECT e FROM Employee e WHERE e.name LIKE :name")
    List<Employee> searchByName(@Param("name") String name);

    @Query("SELECT MAX(e.salary) FROM Employee e")
    Integer getHighestSalary();

    @Query("SELECT MIN(e.salary) FROM Employee e")
    Integer getLowestSalary();

    @Query("SELECT SUM(e.salary) FROM Employee e")
    Long getTotalSalary();

    Employee findByNameAndSalary(String name, int salary);

    List<Employee> findBySalaryBetween(int start, int end);
    List<Employee> findByNameAndDept(String name, String dept);

    List<Employee> findByNameOrDept(String name, String dept);

    List<Employee> findBySalaryGreaterThan(int salary);

    List<Employee> findBySalaryLessThan(int salary);

    List<Employee> findByNameLike(String pattern);

    List<Employee> findByNameContaining(String keyword);

    List<Employee> findByNameStartingWith(String prefix);

    List<Employee> findAllByOrderBySalaryDesc();

    List<Employee> findBySalaryOrderBySalaryDesc(int salary);
}
