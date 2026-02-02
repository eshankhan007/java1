package Tree;

import java.util.*;

public class Employee {
    int empId;
    String empName;

    public Employee(int empId, String empName) {
        this.empId = empId;
        this.empName = empName;
    }

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }


    @Override
    public int hashCode() {
        return 10;
    }


    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Employee)) return false;
        Employee employee = (Employee) o;
        return empId == employee.empId && Objects.equals(empName, employee.empName);
    }


    public static void main(String[] args) {
//        Employee e1 = new Employee(1, "A"); // e1 1000 [1, A]
//        Employee e2 = new Employee(1, "A"); // e1 2000 [1, A]
//
//        Map<Employee, Integer> map = new HashMap<>(); //
//        map.put(e1, 1);
//        map.put(e2, 1);
//
//        System.out.println(map); // [e1, e2]

        List<Integer> list = new ArrayList<>(Arrays.asList(1,2,3));

        list.stream().forEach(n -> list.add(4));

    }

}
