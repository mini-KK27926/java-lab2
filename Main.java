package lab2;

import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice = -1;
        do {
            System.out.println("\n=== Главное меню ===");
            System.out.println("1. Задача 1");
            System.out.println("2. Задача 2");
            System.out.println("3. Задача 3");
            System.out.println("4. Задача 4");
            System.out.println("5. Задача 5");
            System.out.println("0. Выход");
            System.out.print("Выберите задачу: ");

            try {
                choice = scanner.nextInt();
                scanner.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Ошибка. Необходимо ввести номер задачи (целое число)" );
                scanner.nextLine();
                continue;
            }

            switch (choice) {
                case 1:
                    firstTask(scanner);
                    break;
                case 2:
                    secondTask();
                    break;
                case 3:
                    thirdTask();
                    break;
                case 4:
                    forthTask();
                    break;
                case 5:
                    fifthTask();
                    break;
                case 0:
                    System.out.println("Выход");
                    break;
                default:
                    System.out.println("Ошибка выбора");
            }
        } while (choice != 0);

        scanner.close();
    }

    private static void firstTask(Scanner scanner) {
            int choice = -1;
            do {
                System.out.println("\n=== Задача 1 ===");
                System.out.println("3.Имена");
                System.out.println("2.Человек");
                System.out.println("0. Назад в главное меню");
                System.out.print("Выберите задачу: ");

                try {
                    choice = scanner.nextInt();
                    scanner.nextLine();
                } catch (InputMismatchException e) {
                    System.out.println("Ошибка. Необходимо ввести номер задачи (целое число)" );
                    scanner.nextLine();
                    continue;
                }

                switch (choice) {
                    case 3:
                        Name cleopatra = new Name("Клеопатра");
                        Name pushkin = new Name("Пушкин", "Александр", "Сергеевич");
                        Name mayakovsky = new Name("Маяковский", "Владимир");

                        cleopatra.stringForFirstTask();
                        pushkin.stringForFirstTask();
                        mayakovsky.stringForFirstTask();

                        System.out.println(cleopatra);
                        System.out.println(pushkin);
                        System.out.println(mayakovsky);
                        break;
                    case 2:
                        Person cleopatraPerson = new Person("Клеопатра", 152);
                        Person pushkinPerson = new Person("Пушкин", 167);
                        Person vladimirPerson = new Person("Владимир", 189);

                        System.out.println(cleopatraPerson);
                        System.out.println(pushkinPerson);
                        System.out.println(vladimirPerson);
                        break;
                    case 0:
                        System.out.println("Возврат в главное меню");
                        break;
                    default:
                        System.out.println("Ошибка выбора");
                }
            } while (choice != 0);
        }


    private static void secondTask() {
        System.out.println("\n=== Задача 2 ===");
        Department department = new Department("IT");
        Employee employee = new Employee("Козлов", department);
        Employee employee2 = new Employee("Иванов", department);
        Employee employee3 = new Employee("Петров", department);
        department.addEmployeeToDepartment(employee);
        department.addEmployeeToDepartment(employee2);
        department.addEmployeeToDepartment(employee3);
        department.setBossOfDepartment(employee);
        department.printOfEmployees();
    }

    private static void thirdTask() {
        System.out.println("\n=== Задача 3 ===");
        Department department = new Department("IT");
        Employee employee = new Employee("Козлов", department);
        Employee employee2 = new Employee("Иванов", department);
        Employee employee3 = new Employee("Петров", department);
        department.addEmployeeToDepartment(employee);
        department.addEmployeeToDepartment(employee2);
        department.addEmployeeToDepartment(employee3);
        department.setBossOfDepartment(employee);

        System.out.println("Сотрудники IT отдела:");
        department.printOfEmployees();
        Random random = new Random();
        int randomIndex = random.nextInt(department.getEmployeesInDepartment().size());
        Employee randomEmployee = department.getEmployeesInDepartment().get(randomIndex);

        System.out.println("\nМы имеем ссылку на сотрудника по фамилии " + randomEmployee.getEmployeeName());
        System.out.println("Коллеги " + randomEmployee.getEmployeeName() + "а :");
        randomEmployee.printColleagues();
    }

    private static void forthTask() {
        System.out.println("\n=== Задача 4 ===");
        Name cleopatraName = new Name("Клеопатра");
        Name pushkinName = new Name("Пушкин", "Александр", "Сергеевич");
        Name mayakovskyName = new Name("Маяковский", "Владимир");
        Name christoferName = new Name("Бонифатьевич","Христофор");

        cleopatraName.stringForForthTask();
        pushkinName.stringForForthTask();
        mayakovskyName.stringForForthTask();
        christoferName.stringForForthTask();

        System.out.println(cleopatraName);
        System.out.println(pushkinName);
        System.out.println(mayakovskyName);
        System.out.println(christoferName);
    }
    private static void fifthTask(){
        Gun gun = new Gun(3);
        System.out.println(gun);
        for (int i = 0; i < 5; i++) {
            gun.shoot();
        }
    }
}



