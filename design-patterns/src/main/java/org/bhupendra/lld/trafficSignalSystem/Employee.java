package org.bhupendra.lld.trafficSignalSystem;

class Employee {
    private String name;
    private String city;
    private double salary;
    private int age;

    public Employee(String name, String city, double salary, int age) {
        this.name = name;
        this.city = city;
        this.salary = salary;
        this.age = age;
    }

    // Getters
    public String getName() { return name; }
    public String getCity() { return city; }
    public double getSalary() { return salary; }
    public int getAge() { return age; }

    @Override
    public String toString() {
        return name + " from " + city + " ($" + salary + ", age " + age + ")";
    }
}

