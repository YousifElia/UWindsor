public class Main {
    public static void main(String[] args) {

        // Valid Employee
        Employee emp1 = new Employee();
        emp1.setEmployeeName("Alice Johnson");
        emp1.setEmployeeID("A1B2C3");
        emp1.setSalary(80000);
        emp1.setBonusPercentage(10);
        emp1.setAddress("123 Main Street");
        emp1.setJobTitle("Developer");

        // Invalid salary & bonus, then fixed
        Employee emp2 = new Employee();
        emp2.setEmployeeName("Bob Smith");
        emp2.setEmployeeID("B2C3D4");
        emp2.setSalary(250000);  // This will be invalid so it won't be set
        emp2.setBonusPercentage(150);  // bonus must be 0<x<100 so it won't be set
        emp2.setSalary(75000); 
        emp2.setBonusPercentage(15);
        emp2.setAddress(" ");
        emp2.setJobTitle("Manager");

        // Invalid employee ID
        Employee emp3 = new Employee();
        emp3.setEmployeeName("Carol Lee");
        emp3.setEmployeeID("123");  // 6 characters so this wont be set
        emp3.setSalary(65000);
        emp3.setBonusPercentage(5);
        emp3.setAddress("789 Oak Street");
        emp3.setJobTitle("Designer");

        // Display their info using PayrollSystem
        PayrollSystem.DisplayEmployeeInfo(emp1);
        PayrollSystem.DisplayEmployeeInfo(emp2);
        PayrollSystem.DisplayEmployeeInfo(emp3);
    }
}
