import java.util.*;
public class EmployeeManager {

    private final Map<Integer, Employee> employeeMap = new HashMap<>();
    private final Set<String> emailRegistry = new HashSet<>();
    private final Map<String, List<Employee>> departmentIndex = new TreeMap<>();
    public boolean addEmployee(Employee e) {
        if (employeeMap.containsKey(e.getId())) {
            System.out.println("❌ Error: Employee ID " + e.getId() + " already exists.");
            return false;
        }
        if (emailRegistry.contains(e.getEmail())) {
            System.out.println("❌ Error: Email '" + e.getEmail() + "' is already registered.");
            return false;
        }
        employeeMap.put(e.getId(), e);
        emailRegistry.add(e.getEmail());
        departmentIndex.computeIfAbsent(e.getDepartment(), k -> new ArrayList<>()).add(e);
        System.out.println("✅ Employee added successfully: " + e.getName());
        return true;
    }
    public boolean updateEmployee(int id, String name, String department,
                                   String designation, Double salary, String email) {
        Employee e = employeeMap.get(id);
        if (e == null) {
            System.out.println("❌ Error: No employee found with ID " + id);
            return false;
        }
        if (email != null && !email.equalsIgnoreCase(e.getEmail())) {
            if (emailRegistry.contains(email)) {
                System.out.println("❌ Error: Email '" + email + "' is already in use.");
                return false;
            }
            emailRegistry.remove(e.getEmail());
            emailRegistry.add(email);
            e.setEmail(email);
        }
        if (department != null && !department.equalsIgnoreCase(e.getDepartment())) {
            List<Employee> oldList = departmentIndex.get(e.getDepartment());
            if (oldList != null) {
                oldList.remove(e);
                if (oldList.isEmpty()) departmentIndex.remove(e.getDepartment());
            }
            e.setDepartment(department);
            departmentIndex.computeIfAbsent(department, k -> new ArrayList<>()).add(e);
        }

        if (name != null) e.setName(name);
        if (designation != null) e.setDesignation(designation);
        if (salary != null) e.setSalary(salary);

        System.out.println("✅ Employee ID " + id + " updated successfully.");
        return true;
    }
    public boolean deleteEmployee(int id) {
        Employee e = employeeMap.remove(id);
        if (e == null) {
            System.out.println("❌ Error: No employee found with ID " + id);
            return false;
        }
        emailRegistry.remove(e.getEmail());
        List<Employee> list = departmentIndex.get(e.getDepartment());
        if (list != null) {
            list.remove(e);
            if (list.isEmpty()) departmentIndex.remove(e.getDepartment());
        }
        System.out.println("✅ Employee ID " + id + " (" + e.getName() + ") deleted.");
        return true;
    }
    public Employee searchById(int id) {
        return employeeMap.get(id);
    }
    public List<Employee> searchByDepartment(String department) {
        return departmentIndex.getOrDefault(department, Collections.emptyList());
    }
    public List<Employee> searchByName(String keyword) {
        List<Employee> result = new ArrayList<>();
        String lower = keyword.toLowerCase();
        for (Employee e : employeeMap.values()) {
            if (e.getName().toLowerCase().contains(lower)) {
                result.add(e);
            }
        }
        return result;
    }

    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employeeMap.values());
    }

    public List<Employee> getAllSortedByName() {
        List<Employee> list = getAllEmployees();
        list.sort(Comparator.comparing(Employee::getName, String.CASE_INSENSITIVE_ORDER));
        return list;
    }

    public List<Employee> getAllSortedBySalaryDesc() {
        List<Employee> list = getAllEmployees();
        list.sort(Comparator.comparingDouble(Employee::getSalary).reversed());
        return list;
    }

    public List<Employee> getAllSortedById() {
        List<Employee> list = getAllEmployees();
        list.sort(Comparator.comparingInt(Employee::getId));
        return list;
    }
    public Set<String> getAllDepartments() {
        return departmentIndex.keySet();
    }

    public int getTotalEmployees() {
        return employeeMap.size();
    }

    public double getAverageSalary() {
        if (employeeMap.isEmpty()) return 0.0;
        double total = 0;
        for (Employee e : employeeMap.values()) total += e.getSalary();
        return total / employeeMap.size();
    }

    public Map<String, Integer> getDepartmentHeadcount() {
        Map<String, Integer> counts = new TreeMap<>();
        for (Map.Entry<String, List<Employee>> entry : departmentIndex.entrySet()) {
            counts.put(entry.getKey(), entry.getValue().size());
        }
        return counts;
    }
}
