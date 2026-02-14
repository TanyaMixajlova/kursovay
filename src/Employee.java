import java.util.Objects;

public class Employee {
    private final String lastName;
    private final String firstName;
    private final String patronymic;
    private int department;
    private int salary;
    // 2. Добавляем статическую переменную счётчик
    private static int counter = 0;
    // 3. Добавляем поле id
    private int id;


    public Employee(String lastName, String firstName, String patronymic, int department, int salary) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.patronymic = patronymic;
        this.department = department;
        this.salary = salary;
        this.id = counter++;
    }

    // 4. Создаём геттеры и сеттеры
    public String getLastName() {
        return this.lastName;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getPatronymic() {
        return this.patronymic;
    }

    public int getDepartment() {
        return this.department;
    }

    public int getSalary() {
        return this.salary;
    }

    public int getCounter() {
        return this.id;
    }

    public void setDepartment(int department) {
        this.department = department;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    // 6. Реализуем вывод информации
    @Override
    public String toString() {
        return "Сотрудник" + id + " " + "Ф.И.О.-" + " " + this.lastName + " " + this.firstName + " " + this.patronymic + " " + "Отдел №" + " " + this.department + " " + "Зарплата" + " " + this.salary;
    }

    public void printShortInfo() {
        System.out.println("ФИО сотрудника " + this.lastName + " " + this.firstName + " " + this.patronymic + " Оклад " + this.salary);
    }

    // 5. Реализуем контракт equals
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Employee comparison = (Employee) o;
        return salary == comparison.salary && department == comparison.department && Objects.equals(lastName, comparison.lastName) && Objects.equals(firstName, comparison.firstName) && Objects.equals(patronymic, comparison.patronymic);
    }

    @Override
    public int hashCode() {
        return Objects.hash(lastName, firstName, patronymic, department, salary);
    }
}
