package com.employeesystem.employeemanagesystem.controller;

import com.employeesystem.employeemanagesystem.model.Employee;
import com.employeesystem.employeemanagesystem.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Controller
public class EmployeeController {

    @Autowired
    private EmployeeRepository employeeRepository;

    @GetMapping("/")
    public String home() {
        return "redirect:/employees";
    }

    @GetMapping("/employees")
    public String listEmployees(@RequestParam(required = false) String department, Model model) {
        List<Employee> employees;
        if (department != null && !department.isBlank()) {
            employees = employeeRepository.findByDepartmentContainingIgnoreCase(department);
        } else {
            employees = employeeRepository.findAll();
        }
        model.addAttribute("employees", employees);
        model.addAttribute("department", department == null ? "" : department);
        return "employee-list";
    }

    @GetMapping("/employees/new")
    public String newEmployeeForm(Model model) {
        model.addAttribute("employee", new Employee());
        return "employee-form";
    }

    @GetMapping("/employees/edit/{id}")
    public String editEmployeeForm(@PathVariable Long id, Model model) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid employee id: " + id));
        model.addAttribute("employee", employee);
        return "employee-form";
    }

    @PostMapping("/employees/save")
    public String saveEmployee(@ModelAttribute Employee employee) {
        employeeRepository.save(employee);
        return "redirect:/employees";
    }

    @GetMapping("/employees/delete/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        employeeRepository.deleteById(id);
        return "redirect:/employees";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        List<Employee> allEmployees = employeeRepository.findAll();
        long totalEmployees = allEmployees.size();

        Map<String, Long> departmentCounts = new LinkedHashMap<>();
        for (Object[] row : employeeRepository.countEmployeesByDepartment()) {
            String dept = row[0] == null ? "Unassigned" : row[0].toString();
            Long count = (Long) row[1];
            departmentCounts.put(dept, count);
        }

        double totalSalary = allEmployees.stream()
                .mapToDouble(e -> e.getSalary() == null ? 0 : e.getSalary())
                .sum();

        long maxDeptCount = departmentCounts.values().stream()
                .mapToLong(Long::longValue)
                .max()
                .orElse(1);

        model.addAttribute("totalEmployees", totalEmployees);
        model.addAttribute("departmentCounts", departmentCounts);
        model.addAttribute("totalSalary", totalSalary);
        model.addAttribute("maxDeptCount", maxDeptCount);
        return "dashboard";
    }
}