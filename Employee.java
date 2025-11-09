public class Employee {
    private int employee_id;
    private String employee_name;
    private double employee_salary;

    public Employee(int employee_id, String employee_name, double employee_salary) {
        this.employee_id = employee_id;
        this.employee_name = employee_name;
        this.employee_salary = employee_salary;
    }

    public int getEmployeeId() {
        return employee_id;
    }

    public void setEmployeeId(int employee_id) {
        this.employee_id = employee_id;
    }

    public String getEmployeeName() {
        return employee_name;
    }

    public void setEmployeeName(String employee_name) {
        this.employee_name = employee_name;
    }

    public String getEmployeeSalary() {
        return String.format("$%.2f", employee_salary);
    }

    public void displayDetails() {
        System.out.println("Employee ID: " + employee_id);
        System.out.println("Employee Name: " + employee_name);
        System.out.println("Employee Salary: " + getEmployeeSalary());
    }

    public static void main(String[] args) {
        Employee emp = new Employee(101, "Alice Johnson", 55000.75);
        System.out.println("Initial Employee Details:");
        emp.displayDetails();

        emp.setEmployeeId(102);
        emp.setEmployeeName("Bob Smith");
        System.out.println("\nUpdated Employee Details:");
        emp.displayDetails();
    }
}