package br.com.GCprot.services;

import java.util.List;

import br.com.GCprot.entities.Employee;
import br.com.GCprot.entities.Person;
import br.com.GCprot.repository.EmployeeRepository;
import br.com.GCprot.repository.PersonRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;


    @Transactional
    public Employee createEmployee(Employee newEmployee) {
        return employeeRepository.save(newEmployee);
    }



    @Transactional
    public Employee updateEmployee(Employee employeeUpdate) {
        Employee employee = employeeRepository.findById(employeeUpdate.getId())
                .orElseThrow(() -> new RuntimeException("Erro ao encontrar usuário para atualizar"));
        employee.setFunction(employeeUpdate.getFunction());
        employee.setDescription(employeeUpdate.getDescription());
        employee.setWage(employeeUpdate.getWage());

        return employeeRepository.save(employee);
    }

    @Transactional
    public boolean deleteEmployee(int employeeId) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Erro ao encontrar usuário para deletar"));
        employeeRepository.delete(employee);
        return true;
    }

    public Employee readEmployee(int employeeId) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Erro ao encontrar usuário para ler"));
        return employee;
    }

    public List<Employee> readEmployeeAll() {
        return employeeRepository.findAll();
    }
}

