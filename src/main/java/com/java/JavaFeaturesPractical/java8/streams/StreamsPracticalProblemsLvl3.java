package com.java.JavaFeaturesPractical.java8.streams;

import com.java.JavaFeaturesPractical.java8.streams.testClass.Employee;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.*;

public class StreamsPracticalProblemsLvl3 {
    public static void main(String[] args) {

        List<Employee> employeeList = Arrays.asList(new Employee(1, "john", "IT", 60000.0),
                new Employee(2, "David", "HR", 40000),
                new Employee(3, "Sam", "IT", 80000),
                new Employee(4, "Mike", "Finance", 50000),
                new Employee(5, "Alex", "HR", 70000),
                new Employee(6, "Peter", "Finance", 90000),
                new Employee(7, "Chris", "IT", 50000));

//        21. Group employees by department
//•	Input: Employee list above.
//•	Output:
//        IT      → [John, Sam, Chris]
//        HR      → [David, Alex]
//        Finance → [Mike, Peter]
        Map<String, List<Employee>> deptMap = employeeList.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.toList()));
        //can be without Collectors.toList() as sec argument since def value is toList if in change only need to add else its optional

//        deptMap.forEach((dept, emp) ->
//                System.out.println(dept + " -> " + Arrays.toString(emp.stream().map(Employee::getName).toArray())));

//        22. Count employees in each department
//                - Output:
//        IT      → 3
//        HR      → 2
//        Finance → 2

        Map<String, List<Employee>> deptMap2 = employeeList.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));

//        deptMap2.forEach((dep,emp)->System.out.println(dep+" -> "+emp.stream().count()));
        //TODO : to try sort desc order by no of emp count wise

//        23. Find the highest-paid employee
//                - Output: Peter (90000)

        Employee employee = employeeList.stream()
                .max(Comparator.comparing(Employee::getSalary))
                .orElse(new Employee());
//        System.out.println(employee.getName() + " (" + (int)employee.getSalary() + ") ");

//        24. Find the highest-paid employee in each department
//        - Output:
//        IT      → Sam (80000)
//        HR      → Alex (70000)
//        Finance → Peter (90000)

        Map<String, List<Employee>> dept4 = employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment));
//        System.out.println("1st result using max");
//
//        dept4.forEach((dep, emp) -> System.out.println(dep + " -> " + emp.stream()
//                .max(Comparator.comparing(Employee::getSalary))
//                .orElse(new Employee())));
//
//        System.out.println("2nd result using desc order sort and findFirst");
//        dept4.forEach((dep, emp) -> System.out.println(dep + " -> " + emp.stream()
//                .sorted(Comparator.comparing(Employee::getSalary).reversed())
//                .findFirst()
//                .orElse(new Employee())));


//        25. Find average salary by department
//                - Output:
//        IT      → 63333.33
//        HR      → 55000.00
//        Finance → 70000.00
        deptMap.forEach((dep,emp)->System.out.println(dep+" -> "+String.format("%.2f",emp.stream().mapToDouble(Employee::getSalary).average().orElse(0.0))));

        //some of the methods used here
        //1)Collectors.groupingBy(n1,n2) -> based on n1 it creates map with n1 value filtered and store the n2 values which matches n1 since its default value is toList() since we can ignore n2 also
        //Remember: groupingBy() has a default toList() collector. You only need to specify a downstream collector when you want something different, such as counting(), summingDouble() or mapping().
        //2)forEach() -> to iterate over the list of arrays or values
        //3):: -> method reference instead of calling the method we call it with the className and method name separated by :: with left adn right respectively


    }
}
