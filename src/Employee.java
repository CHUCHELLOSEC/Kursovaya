import java.util.Objects;
public class Employee {
    private static int counter = 0; // счётчик для генерации id

    private final int id;
    private final String fullName;
    private final int department;   // отдел от 1 до 5
    private int salary;       // зарплата

    public Employee(String fullName, int department, int salary) {
        this.id = ++counter;      // уникальный id.
        this.fullName = fullName;
        this.department = department;
        this.salary = salary;
    }

    // Геттеры
    public int getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public int getDepartment() {
        return department;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    // equals только по зарплате (для бухгалтерского учёта).
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Employee employee = (Employee) obj;
        return salary == employee.salary;
    }

    @Override
    public int hashCode() {
        return Objects.hash(salary);
    }

    // Полный вывод данных.
    @Override
    public String toString() {
        return String.format("ID: %d | ФИО: %s | Отдел: %d | Зарплата: %d",
                id, fullName, department, salary);
    }

    // Краткий вывод (ФИО + зарплата).
    public void printShortInfo() {
        System.out.printf("ФИО: %s | Зарплата: %d%n", fullName, salary);
    }
}