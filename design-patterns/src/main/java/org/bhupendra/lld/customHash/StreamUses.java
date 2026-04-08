package org.bhupendra.lld.customHash;


import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;

public class StreamUses {
    public static void main(String[] args) {
        List<Employee> employees = List.of(
                new Employee("Alice", "New York", 85000, 30),
                new Employee("Bob", "New York", 92000, 35),
                new Employee("Charlie", "San Francisco", 78000, 25),
                new Employee("David", "San Francisco", 88000, 28),
                new Employee("Eve", "Chicago", 82000, 32),
                new Employee("Frank", "Chicago", 73000, 29)
        );

        employees.stream().forEach(System.out::println);

        Map<String,List<Employee>> byCity = employees.stream()
                .collect(Collectors.groupingBy(Employee::getCity));

        Map<String,Long> countByCity = employees.stream()
                .collect(Collectors.groupingBy(Employee::getCity,Collectors.counting()));

        Map<String,Double> avgSalaryByCity = employees.stream()
                .collect(Collectors.groupingBy(Employee::getCity, Collectors.averagingDouble(Employee::getSalary)));

        Map<String, Optional<Employee>> highestPaidByCity =
                employees.stream().
                        collect(Collectors.groupingBy(
                                Employee::getCity,Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))));

        Map<String, Optional<Employee>> youngestByCity = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getCity,
                        Collectors.minBy(Comparator.comparingInt(Employee::getAge))
                ));
        List<Employee> highEarners = employees.stream()
                .filter(emp -> emp.getSalary() > 80000)
                .toList();

        Map<String,List<String>> names = employees.stream()
                .collect(Collectors.groupingBy(Employee::getCity, Collectors.mapping(Employee::getName, Collectors.toList())));

        ExecutorService executor = Executors.newFixedThreadPool(3);

        Runnable task = () -> System.out.println("Thread: " + Thread.currentThread().getName());
        executor.submit(task);
        executor.shutdown();

        DeadlockExample example = new DeadlockExample();
        example.method1();
        example.method2();

    }

}
