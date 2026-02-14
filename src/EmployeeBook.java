public class EmployeeBook {
    public Employee[] employeeBase = new Employee[10];

    //добавление сотрудников в книгу
    public boolean addEmployee(Employee employee) {
        for (int i = 0; i < employeeBase.length; i++) {
            if (employeeBase[i] == null) {
                employeeBase[i] = employee;
                return true;
            }
        }
        return false;
    }

    // печать сотрудников
    public void listOfEmployees() {
        for (Employee element : employeeBase) {
            if (element != null)
                System.out.println(element.toString());
        }
    }

    public double averageSalary() {
        int sum = 0;
        int counter = 0;
        double average = 0;
        for (int i = 0; i < employeeBase.length; i++) {
            if (employeeBase[i] != null) {
                counter++;
                sum += employeeBase[i].getSalary();
            } else {
                break;
            }
            average = (double) sum / counter;

        }
        System.out.println("Средняя зарплата " + average);
        return average;
    }

    public void calculationTax() {
        double tax = 0;
        String scheme = "proportional";
        switch (scheme) {
            case "progressive":
                for (int i = 0; i < employeeBase.length; i++) {
                    if (employeeBase[i] != null) {
                        if (employeeBase[i].getSalary() < 150) {
                            tax = employeeBase[i].getSalary() * 0.13;
                            System.out.println("Зарплата" + employeeBase[i].getSalary() + " налог составляет " + tax);
                        } else if (employeeBase[i].getSalary() < 350) {
                            tax = employeeBase[i].getSalary() * 0.17;
                            System.out.println("Зарплата" + employeeBase[i].getSalary() + " налог составляет " + tax);
                        } else if (employeeBase[i].getSalary() > 350) {
                            tax = employeeBase[i].getSalary() * 0.21;
                            System.out.println("Зарплата" + employeeBase[i].getSalary() + " налог составляет " + tax);
                        }
                    }
                }
                break;

            case "proportional":
                for (int i = 0; i < employeeBase.length; i++) {
                    if (employeeBase[i] != null) {
                        tax = employeeBase[i].getSalary() * 0.13;
                        System.out.println("Зарплата " + employeeBase[i].getSalary() + " налог составляет " + tax);
                    }
                }
                break;
            default:
                System.out.println("Такой формулы расчета нет");
                break;
        }
    }

    public void indexTheSalary(int department, int percent) {
        for (Employee element : employeeBase) {
            if (element == null || element.getDepartment() != department) {
                continue;
            }
            element.setSalary(element.getSalary() + (element.getSalary() * percent / 100));
            System.out.println("Новая зарплата сотрудника: " + element.getLastName()+" "+element.getFirstName()+" "+element.getPatronymic()+" "+ element.getSalary());
        }
    }

    public void printEmployeeMore(int department, int salary) {
        for (Employee element : employeeBase) {
            if (element.getDepartment() == department && element.getSalary() > salary) {
                element.printShortInfo();
                System.out.println(" Порядковый номер сотрудника " + element.getCounter());
                break;
            }else System.out.println("Идет поиск сотрудника ");
        }
    }


    public void printEmployeeLess(int wage, int employeeNumber) {
        int i = 0;
        int counter = 0;
        while (i < employeeBase.length) {
            if (employeeBase[i] != null) {
                if (employeeBase[i].getSalary() < wage) {
                    if (counter == employeeNumber) {
                        break;
                    }
                    counter++;
                    employeeBase[i].printShortInfo();
                }
            }
            i++;
        }
    }

    // сравнение зарплат
    public boolean searchEmployee(Employee employee) {
        for (Employee element : employeeBase) {
            if (element != null) {
                if (element.equals(employee)) {
                    return true;
                }
            }
        }
        return false;
    }

    // поиск по id
    public void searchId(int id) {
        for (Employee element : employeeBase) {
            if (element != null && element.getCounter() == id) {
                System.out.println(" Индивидуальный номер " + element.getCounter()+" " + element.getLastName()+" "+element.getFirstName()+" "+element.getPatronymic());
                break;
            }
        }
    }
}






