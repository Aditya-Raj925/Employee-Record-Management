import java.util.*;
public class Main {

    private static final EmployeeManager manager = new EmployeeManager();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        loadSampleData();

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");
            switch (choice) {
                case 1 -> addEmployeeFlow();
                case 2 -> updateEmployeeFlow();
                case 3 -> deleteEmployeeFlow();
                case 4 -> searchByIdFlow();
                case 5 -> searchByDepartmentFlow();
                case 6 -> searchByNameFlow();
                case 7 -> displayAll(manager.getAllSortedById(), "All Employees (by ID)");
                case 8 -> displayAll(manager.getAllSortedByName(), "All Employees (by Name)");
                case 9 -> displayAll(manager.getAllSortedBySalaryDesc(), "All Employees (by Salary, High to Low)");
                case 10 -> showDepartmentSummary();
                case 11 -> showStatistics();
                case 0 -> {
                    running = false;
                    System.out.println("Exiting. Goodbye!");
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
            System.out.println();
        }
        sc.close();
    }

    private static void printMenu() {
        System.out.println("=========================================");
        System.out.println("   EMPLOYEE RECORD MANAGEMENT SYSTEM");
        System.out.println("=========================================");
        System.out.println(" 1. Add Employee");
        System.out.println(" 2. Update Employee");
        System.out.println(" 3. Delete Employee");
        System.out.println(" 4. Search by ID");
        System.out.println(" 5. Search by Department");
        System.out.println(" 6. Search by Name (keyword)");
        System.out.println(" 7. View All (sorted by ID)");
        System.out.println(" 8. View All (sorted by Name)");
        System.out.println(" 9. View All (sorted by Salary)");
        System.out.println("10. Department Summary");
        System.out.println("11. Statistics (count, average salary)");
        System.out.println(" 0. Exit");
        System.out.println("=========================================");
    }

    private static void addEmployeeFlow() {
        System.out.println("--- Add New Employee ---");
        int id = readInt("Enter ID: ");
        String name = readString("Enter Name: ");
        String dept = readString("Enter Department: ");
        String designation = readString("Enter Designation: ");
        double salary = readDouble("Enter Salary: ");
        String email = readString("Enter Email: ");
        manager.addEmployee(new Employee(id, name, dept, designation, salary, email));
    }

    private static void updateEmployeeFlow() {
        System.out.println("--- Update Employee ---");
        int id = readInt("Enter ID of employee to update: ");
        Employee existing = manager.searchById(id);
        if (existing == null) {
            System.out.println("❌ No employee found with ID " + id);
            return;
        }
        System.out.println("Current record -> " + existing);
        System.out.println("Leave a field blank to keep it unchanged.");

        String name = readOptionalString("New Name: ");
        String dept = readOptionalString("New Department: ");
        String designation = readOptionalString("New Designation: ");
        String salaryStr = readOptionalString("New Salary: ");
        String email = readOptionalString("New Email: ");

        Double salary = (salaryStr == null) ? null : Double.parseDouble(salaryStr);
        manager.updateEmployee(id, name, dept, designation, salary, email);
    }

    private static void deleteEmployeeFlow() {
        int id = readInt("Enter ID of employee to delete: ");
        manager.deleteEmployee(id);
    }

    private static void searchByIdFlow() {
        int id = readInt("Enter ID: ");
        Employee e = manager.searchById(id);
        System.out.println(e != null ? e : "❌ No employee found with ID " + id);
    }

    private static void searchByDepartmentFlow() {
        String dept = readString("Enter Department name: ");
        List<Employee> list = manager.searchByDepartment(dept);
        displayAll(list, "Employees in '" + dept + "'");
    }

    private static void searchByNameFlow() {
        String keyword = readString("Enter name keyword: ");
        List<Employee> list = manager.searchByName(keyword);
        displayAll(list, "Employees matching '" + keyword + "'");
    }

    private static void displayAll(List<Employee> list, String title) {
        System.out.println("--- " + title + " ---");
        if (list.isEmpty()) {
            System.out.println("(no records found)");
            return;
        }
        for (Employee e : list) {
            System.out.println(e);
        }
    }

    private static void showDepartmentSummary() {
        System.out.println("--- Department Headcount ---");
        Map<String, Integer> counts = manager.getDepartmentHeadcount();
        if (counts.isEmpty()) {
            System.out.println("(no departments yet)");
            return;
        }
        for (Map.Entry<String, Integer> entry : counts.entrySet()) {
            System.out.printf("%-15s : %d employee(s)%n", entry.getKey(), entry.getValue());
        }
    }

    private static void showStatistics() {
        System.out.println("--- Statistics ---");
        System.out.println("Total Employees : " + manager.getTotalEmployees());
        System.out.printf("Average Salary  : %.2f%n", manager.getAverageSalary());
        System.out.println("Departments     : " + manager.getAllDepartments());
    }

    private static void loadSampleData() {
        manager.addEmployee(new Employee(101, "Aarav Sharma", "Engineering", "Software Engineer", 65000, "aarav@company.com"));
        manager.addEmployee(new Employee(102, "Priya Verma", "HR", "HR Manager", 58000, "priya@company.com"));
        manager.addEmployee(new Employee(103, "Rohan Gupta", "Engineering", "Senior Engineer", 85000, "rohan@company.com"));
        manager.addEmployee(new Employee(104, "Sneha Singh", "Finance", "Financial Analyst", 60000, "sneha@company.com"));
        manager.addEmployee(new Employee(105, "Kabir Khan", "Sales", "Sales Executive", 50000, "kabir@company.com"));
        System.out.println();
    }

    // ----- Input helpers -----

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static String readString(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }
    private static String readOptionalString(String prompt) {
        System.out.print(prompt);
        String line = sc.nextLine().trim();
        return line.isEmpty() ? null : line;
    }
}
