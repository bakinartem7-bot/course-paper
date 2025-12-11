public class EmployeeBook {
    private Employee[] employees = new Employee[10];

    public boolean addEmployee(Employee employee) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                employees[i] = employee;
                return true;
            }
        }
        return false;
    }

    public void printAllEmployees() {
        for (Employee employee : employees) {
            if (employee != null) {
                System.out.println(employee);
            }
        }
    }

    public double calculateAverageSalary() {
        int sum = 0;
        int count = 0;
        for (Employee employee : employees) {
            if (employee != null) {
                sum += employee.getSalary();
                count++;
            }
        }
        if (count > 0) return (double) sum / count;
        else {
            return 0;
        }
    }

    public void calculateTaxes(String taxType) {
        for (Employee employee : employees) {
            if (employee != null) {
                double tax = 0;
                switch (taxType) {
                    case "PROPORTIONAL":
                        tax = employee.getSalary() * 0.13;
                        break;
                    case "PROGRESSIVE":
                        if (employee.getSalary() <= 150) {
                            tax = employee.getSalary() * 0.13;
                        } else if (employee.getSalary() <= 350) {
                            tax = employee.getSalary() * 0.17;
                        } else {
                            tax = employee.getSalary() * 0.21;
                        }
                        break;
                }
                System.out.println("Сотрудник " + employee.getFullName() +
                        ", налог: " + tax);
            }
        }
    }

    public void indexSalaries(int department, double percent) {
        for (Employee employee : employees) {
            if (employee == null) continue;
            if (employee.getDepartment() != department) continue;

            int newSalary = (int) (employee.getSalary() * (1 + percent / 100));
            employee.setSalary(newSalary);
        }
    }

    public void findFirstEmployeeByDepartmentAndSalary(int department, int wage) {
        for (int i = 0; i < employees.length; i++) {
            Employee employee = employees[i];
            if (employee == null) continue;
            if (employee.getDepartment() == department && employee.getSalary() > wage) {
                System.out.println("Найден сотрудник на позиции " + (i + 1) + ":");
                employee.printShortInfo();
                break;
            }
        }
    }

    public void findEmployeesBySalary(int wage, int employeeNumber) {
        int foundCount = 0;
        int index = 0;
        while (index < employees.length && foundCount < employeeNumber) {
            Employee employee = employees[index];
            if (employee != null && employee.getSalary() < wage) {
                employee.printShortInfo();
                foundCount++;
            }
            index++;
        }
    }

    public boolean containsEmployee(Employee employee) {
        for (Employee emp : employees) {
            if (emp != null && emp.equals(employee)) {
                return true;
            }
        }
        return false;
    }

    public Employee getEmployeeById(int id) {
        for (Employee employee : employees) {
            if (employee != null && employee.getId() == id) {
                return employee;
            }
        }
        return null;
    }
}