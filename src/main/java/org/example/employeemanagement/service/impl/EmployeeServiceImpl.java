package org.example.employeemanagement.service.impl;

import org.example.employeemanagement.entity.Employee;
import org.example.employeemanagement.exception.ResourceNotFoundException;
import org.example.employeemanagement.repository.EmployeeRepository;
import org.example.employeemanagement.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repository;

    @Override
    public Employee createEmployee(Employee employee) {
        return repository.save(employee);
    }

    @Override
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    @Override
    public Employee getEmployeeById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id " + id));
    }

    @Override
    public Employee updateEmployee(Long id, Employee employee) {
        Employee existing = getEmployeeById(id);

        existing.setFirstName(employee.getFirstName());
        existing.setLastName(employee.getLastName());
        existing.setEmail(employee.getEmail());
        existing.setDepartment(employee.getDepartment());
        existing.setSalary(employee.getSalary());
        existing.setJoiningDate(employee.getJoiningDate());

        return repository.save(existing);
    }

    @Override
    public Employee patchEmployee(Long id, Employee employee) {
        Employee existing = getEmployeeById(id);

        if (employee.getFirstName() != null)
            existing.setFirstName(employee.getFirstName());

        if (employee.getLastName() != null)
            existing.setLastName(employee.getLastName());

        if (employee.getEmail() != null)
            existing.setEmail(employee.getEmail());

        if (employee.getDepartment() != null)
            existing.setDepartment(employee.getDepartment());

        if (employee.getSalary() != null)
            existing.setSalary(employee.getSalary());

        if (employee.getJoiningDate() != null)
            existing.setJoiningDate(employee.getJoiningDate());

        return repository.save(existing);
    }

    @Override
    public void deleteEmployee(Long id) {
        Employee employee = getEmployeeById(id);
        repository.delete(employee);
    }
}
