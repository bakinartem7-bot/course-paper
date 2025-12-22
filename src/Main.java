public class Main {
    public static void main(String[] args) {
        EmployeeBook book = new EmployeeBook();

        System.out.println("Добавление сотрудников:");
        System.out.println(book.addEmployee(new Employee("Иванов И.И.", 1, 100)));
        System.out.println(book.addEmployee(new Employee("Петров П.П.", 2, 200)));
        System.out.println(book.addEmployee(new Employee("Сидоров С.С.", 1, 300)));
        System.out.println(book.addEmployee(new Employee("Козлов К.К.", 3, 400)));
        System.out.println(book.addEmployee(new Employee("Морозов М.М.", 2, 120)));
        System.out.println(book.addEmployee(new Employee("Волков В.В.", 1, 250)));
        System.out.println(book.addEmployee(new Employee("Соколов С.С.", 4, 180)));
        System.out.println(book.addEmployee(new Employee("Михайлов М.М.", 5, 320)));
        System.out.println(book.addEmployee(new Employee("Фёдоров Ф.Ф.", 3, 140)));
        System.out.println(book.addEmployee(new Employee("Андреев А.А.", 2, 380)));

        System.out.println("Попытка добавить 11-го сотрудника: " +
                book.addEmployee(new Employee("Новый Сотрудник", 1, 160)));

        System.out.println("Список всех сотрудников:");
        book.printAllEmployees();

        System.out.println("Средняя зарплата: " + book.calculateAverageSalary());

        System.out.println("Налоги (пропорциональные):");
        book.calculateTaxes("PROPORTIONAL");

        System.out.println("Налоги (прогрессивные):");
        book.calculateTaxes("PROGRESSIVE");

        System.out.println("Индексация зарплат отдела 1 на 10%:");
        book.indexSalaries(1, 10);
        book.printAllEmployees();

        System.out.println("Поиск первого сотрудника отдела 2 с зарплатой > 150:");
        book.findFirstEmployeeByDepartmentAndSalary(2, 150);

        System.out.println("Поиск первых 3 сотрудников с зарплатой < 200:");
        book.findEmployeesBySalary(200, 3);

        System.out.println("Проверка наличия сотрудника с зарплатой 200: " +
                book.containsEmployee(new Employee("Тест", 1, 200)));

        System.out.println("Получение сотрудника по id=3:");
        Employee emp = book.getEmployeeById(3);
        if (emp != null) {
            emp.printShortInfo();
        } else {
            System.out.println("Сотрудник не найден");
        }
    }
}