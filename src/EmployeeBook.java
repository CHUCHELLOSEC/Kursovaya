public class EmployeeBook {
    private final Employee[] employees = new Employee[10];

    // 1. Вывод всех сотрудников (не null).
    public void printAllEmployees() {
        System.out.println("\n=== Список всех сотрудников ===");
        for (Employee e : employees) {
            if (e != null) {
                System.out.println(e);
            }
        }
    }

    // 2. Среднее значение зарплат.
    public double calculateAverageSalary() {
        int totalSalary = 0;
        int count = 0;
        for (Employee e : employees) {
            if (e != null) {
                totalSalary += e.getSalary();
                count++;
            }
        }
        return count == 0 ? 0 : (double) totalSalary / count;
    }

    // 3. Расчёт налогов по заданной схеме.
    public void calculateTax(String type) {
        double taxSum = 0;
        for (Employee e : employees) {
            if (e == null) continue;
            int salary = e.getSalary();
            double taxRate;
            switch (type.toUpperCase()) {
                case "PROPORTIONAL":
                    taxRate = 0.13;
                    break;
                case "PROGRESSIVE":
                    if (salary <= 150) taxRate = 0.13;
                    else if (salary <= 350) taxRate = 0.17;
                    else taxRate = 0.21;
                    break;
                default:
                    System.out.println("Неверный тип налога. Используйте PROPORTIONAL или PROGRESSIVE.");
                    return;
            }
            taxSum += salary * taxRate;
        }
        System.out.printf("Общая сумма налога (%s): %.2f%n", type.toUpperCase(), taxSum);
    }

    // 4. Индексация зарплат сотрудников отдела.
    public void indexSalaryByDepartment(int department, int percent) {
        System.out.printf("\nИндексация зарплат отдела %d на %d%%:%n", department, percent);
        for (Employee e : employees) {
            if (e == null) continue;
            if (e.getDepartment() != department) continue;
            if (percent == 0) {
                System.out.println("Пропуск: процент индексации = 0");
                continue;
            }
            int newSalary = e.getSalary() + (e.getSalary() * percent / 100);
            e.setSalary(newSalary);
            System.out.printf("Сотрудник %s: зарплата увеличена до %d%n",
                    e.getFullName(), newSalary);
        }
    }

    // 5. Найти первого сотрудника отдела с зарплатой выше wage.
    public void findFirstEmployeeAboveSalary(int department, int wage) {
        System.out.printf("\nПоиск первого сотрудника отдела %d с зарплатой выше %d:%n", department, wage);
        for (int i = 0; i < employees.length; i++) {
            Employee e = employees[i];
            if (e != null && e.getDepartment() == department && e.getSalary() > wage) {
                System.out.printf("Порядковый номер в списке: %d%n", i + 1);
                e.printShortInfo();
                return;
            }
        }
        System.out.println("Сотрудник не найден.");
    }

    // 6. Вывести первых employeeNumber сотрудников с зарплатой меньше wage.
    public void printFirstEmployeesBelowWage(int wage, int employeeNumber) {
        System.out.printf("\nПервые %d сотрудников с зарплатой меньше %d:%n", employeeNumber, wage);
        int found = 0;
        int index = 0;
        while (index < employees.length && found < employeeNumber) {
            Employee e = employees[index];
            if (e != null && e.getSalary() < wage) {
                e.printShortInfo();
                found++;
            }
            index++;
            if (found < employeeNumber && index == employees.length) {
                System.out.println("Достигнут конец массива, найдено только " + found + " сотрудников.");
                break;
            }
        }
    }

    // 7. Проверка наличия сотрудника (по зарплате).
    public boolean containsEmployee(Employee employee) {
        if (employee == null) return false;
        for (Employee e : employees) {
            if (e != null && e.equals(employee)) {
                return true;
            }
        }
        return false;
    }

    // 8. Добавление сотрудника в первую свободную ячейку.
    public void addEmployee(Employee employee) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                employees[i] = employee;
                System.out.printf("Сотрудник %s добавлен на позицию %d%n",
                        employee.getFullName(), i + 1);
                return;
            }
        }
        System.out.println("Нет свободных мест для добавления сотрудника.");
    }

    // 9. Поиск сотрудника по id.
    public Employee getEmployeeById(int id) {
        for (Employee e : employees) {
            if (e != null && e.getId() == id) {
                return e;
            }
        }
        return null;
    }
}