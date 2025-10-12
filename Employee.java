package lab2;

//Задача 2. Сотрудники и отделы.
//Создайте сущность Сотрудник, которая описывается именем (в строковой форме) и отделом, в
//котором сотрудник работает, причем у каждого отдела есть название и начальник, который
//также является Сотрудником. Сотрудник может быть приведен к текстовой форме вида: “Имя
//работает в отделе Название, начальник которого Имя”. В случае если сотрудник является
//руководителем отдела, то текстовая форма должна быть “Имя начальник отдела Название”.
//Необходимо выполнить следующие задачи:
//1. Создать Сотрудников Петрова, Козлова, Сидорова работающих в отделе IT.
//2. Сделать Козлова начальником IT отдела.
//3. Вывести на экран текстовое представление всех трех Сотрудников (у всех троих должен
//оказаться один и тот же отдел и начальник).

//Задача 3. Сотрудники и отделы.
//Измените решение, полученное в задаче 2.4 таким образом, чтобы имея ссылку на сотрудника,
//можно было бы узнать список всех сотрудников этого отдела.
public class Employee {
    private String employeeName;
    private Department department;

    public Employee(String employeeName, Department department){
        this.employeeName = employeeName;
        this.department = department;
    }

    public Department getDepartment() {
        return department;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getEmployeeName() {
        return employeeName;
    }
    public void printColleagues() {
        System.out.println("Сотрудники отдела " + department.getDepartmentName() + ":");
        for (Employee e : department.getEmployeesInDepartment()) {
            if (!e.equals(this)) {
                System.out.println(" - " + e.getEmployeeName());
            }
        }
    }


    @Override
    public String toString() {
        if (this.equals(department.getBossOfDepartment())) {
            return employeeName + " начальник отдела " + department.getDepartmentName();
        } else {
            return employeeName + " работает в отделе " + department.getDepartmentName() + ", начальник отдела " + department.getBossOfDepartment().getEmployeeName();
        }
    }
}
