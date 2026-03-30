void main() {
    EmployeeBook book = new EmployeeBook();

    // 1. Добавляем 11 сотрудников (последний не добавится из-за нехватки места).
    IO.println("=== Заполнение EmployeeBook ===");
    for (int i = 1; i <= 11; i++) {
        Employee emp = new Employee(
                "Сотрудник " + i,
                (i % 5) + 1,          // отдел 1..5
                50 + i * 30           // зарплата от 80 до 380
        );
        book.addEmployee(emp);
    }

    // 2. Вывод всех сотрудников.
    book.printAllEmployees();

    // 3. Средняя зарплата.
    System.out.printf("\nСредняя зарплата: %.2f%n", book.calculateAverageSalary());

    // 4. Налоги.
    book.calculateTax("PROPORTIONAL");
    book.calculateTax("PROGRESSIVE");

    // 5. Индексация зарплат отдела 3 на 10%.
    book.indexSalaryByDepartment(3, 10);
    book.printAllEmployees(); // проверим изменения

    // 6. Поиск первого сотрудника в отделе 2 с зарплатой > 200.
    book.findFirstEmployeeAboveSalary(2, 200);

    // 7. Вывод первых 3 сотрудников с зарплатой < 250.
    book.printFirstEmployeesBelowWage(250, 3);

    // 8. Проверка containsEmployee (по зарплате)
    Employee testEmployee1 = new Employee("Тестовый", 1, 380); // зарплата 380 есть
    Employee testEmployee2 = new Employee("Тестовый", 1, 999); // зарплата 999 отсутствует
    IO.println("\n=== Проверка наличия сотрудников (по зарплате) ===");
    IO.println("Сотрудник с зарплатой 380: " + book.containsEmployee(testEmployee1));
    IO.println("Сотрудник с зарплатой 999: " + book.containsEmployee(testEmployee2));

    // 9. Поиск по id.
    IO.println("\n=== Поиск сотрудника по id ===");
    Employee found = book.getEmployeeById(5);
    if (found != null) {
        IO.println("Найден: " + found);
    } else {
        IO.println("Сотрудник с id 5 не найден.");
    }

    Employee notFound = book.getEmployeeById(99);
    if (notFound != null) {
        IO.println("Найден: " + notFound);
    } else {
        IO.println("Сотрудник с id 99 не найден.");
    }
}