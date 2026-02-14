import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Employee employee1 = new Employee("Иванов", "Иван", "Петрович", 1, 150);
        Employee employee2 = new Employee("Петров", "Николай", "Иванович", 2, 150);
        Employee employee3 = new Employee("Сидоров", "Егор", "Максимович", 3, 50);
        Employee employee4 = new Employee("Колесников", "Михаил", "Васильевич", 4, 400);
        Employee employee5 = new Employee("Фоминов", "Павел", "Юрьевич", 5, 260);
        Employee employee6 = new Employee("Смирнов", "Семен", "Семенович", 1, 200);
        Employee employee7 = new Employee("Николаев", "Николай", "Николаевич", 2, 270);
        Employee employee8 = new Employee("Андреев", "Андрей", "Андреевич", 3, 60);
        Employee employee9 = new Employee("Максимов", "Максим", "Олегович", 4, 120);
        Employee employee10 = new Employee("Юрьев", "Юрий", "Александрович", 5, 380);
        Employee employee11 = new Employee("Сидоров", "Егор", "Максимович", 3, 50);
//создать книгу массив
        EmployeeBook book = new EmployeeBook();
        //заполнить массив сотрудниками


        book.addEmployee(employee1);
        book.addEmployee(employee2);
        book.addEmployee(employee3);
        book.addEmployee(employee4);
        book.addEmployee(employee5);
        book.addEmployee(employee6);
        book.addEmployee(employee7);
        book.addEmployee(employee8);
        book.addEmployee(employee9);
        book.addEmployee(employee10);
        book.addEmployee(employee10);
        book.addEmployee(employee11);

//вызов метода вывод сотрудников
        book.listOfEmployees();

        book.averageSalary();

        book.calculationTax();

        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите номер отдела для индексации зарплаты: ");
        int department = scanner.nextInt();
        System.out.print("Введите процент индексации ЗП ");
        int percent = scanner.nextInt();
        book.indexTheSalary(department, percent);


        Scanner scanner1 = new Scanner(System.in);
        System.out.print("Введите номер отдела для поиска сотрудника: ");
        int department1 = scanner1.nextInt();
        System.out.print("Введите зарплату выше которой надо найти: ");
        int salary1 = scanner1.nextInt();
        book.printEmployeeMore(department1, salary1);

        Scanner scanner2 = new Scanner(System.in);
        System.out.print("Введите зарплату ниже которой надо найти: ");
        int wage = scanner2.nextInt();
        System.out.print("Сколько сотрудников надо найти: ");
        int employeeNumber = scanner2.nextInt();
        book.printEmployeeLess(wage, employeeNumber);

        //бухгалтерский поиск
        Employee employeeToFind = new Employee("Смирнов", "Семен", "Семенович", 1, 200);
        System.out.println("Есть сотрудник с такой зарплатой: " + book.searchEmployee(employeeToFind));

        boolean isAdded = book.addEmployee(employeeToFind);
        System.out.println("Добавление  сотрудника: " + isAdded);


        Scanner scanner3 = new Scanner(System.in);
        System.out.print("Введите номер сотрудника ");
        int id = scanner3.nextInt();
        book.searchId(id);
        scanner.close();
    }


}