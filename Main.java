public class Main {

    public static void main(String[] args) {

        EmployeeDAO dao = new EmployeeDAO();

        Employee e1 = new Employee(101, "Hari", "Developer", 30000, "CSE");
        Employee e2 = new Employee(102, "Rahul", "Tester", 25000, "Testing");
        Employee e3 = new Employee(103, "Priya", "Manager", 50000, "HR");

        dao.insertEmployee(e1);
        dao.insertEmployee(e2);
        dao.insertEmployee(e3);

        System.out.println("\n========== SEARCH EMPLOYEE ==========");

        dao.searchEmployee(101);

        System.out.println("\n========== UPDATE SALARY ==========");

        dao.updateSalary(101, 40000);

        System.out.println("\n========== SALARY INCREMENT ==========");

        dao.updateSalary(102, 10, true);

        System.out.println("\n========== UPDATED DETAILS ==========");

        dao.searchEmployee(101);
        dao.searchEmployee(102);
    }
}