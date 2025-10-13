# ОБЪКТНО-ОРИЕНТИРОВАННОЕ ПРОГРАММИРОВАНИЕ
# ЛАБОРАТОРНАЯ РАБОТА №2
# Лабораторная работа №2 — Объектно-ориентированное программирование

## Оглавление
1. [Главное меню](#главное-меню)
2. [Задача 1 — Имена и Человек](#задача-1--имена-и-человек)
   - [Меню подзадач](#меню-подзадач)
   - [Задача 1.3 — Имена](#задача-13--имена)
     - [Условие задачи](#условие-задачи)
     - [Решение](#решение)
   - [Задача 1.2 — Человек](#задача-12--человек)
3. [Задача 2 — Сотрудники и отделы](#задача-2--сотрудники-и-отделы)
   - [Условие задачи](#условие-задачи-1)
   - [Решение](#решение-1)
4. [Задача 3 — Сотрудники и отделы (список коллег)](#задача-3--сотрудники-и-отделы-список-коллег)
   - [Условие задачи](#условие-задачи-2)
   - [Решение](#решение-2)
5. [Задача 4 — Создание имён (расширенная версия)](#задача-4--создание-имён-расширенная-версия)
   - [Условие задачи](#условие-задачи-3)
   - [Решение](#решение-3)
6. [Задача 5 — Пистолет стреляет](#задача-5--пистолет-стреляет)
   - [Условие задачи](#условие-задачи-4)
   - [Решение](#решение-4)


## Главное меню
- Главное меню реализовано при помощи цикла do-while для удобного взаимодействия пользователя с программой
- В главном меню можно выбрать номер задачи 1-5, либо выйти из программы, при вводе 0

💡 **Заметка:** начальное значение переменной choice равно -1,
чтобы цикл do...while мог начаться и выполнялся хотя бы один раз 
```java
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
```
- При вводе некорректного значения получаем ошибку InputMismatchException (ошибка ввода) и сообщаем пользователю об ошибке
```java
            try {
                choice = scanner.nextInt();
                scanner.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Ошибка. Необходимо ввести номер задачи (целое число)" );
                scanner.nextLine();
                continue;
            }
```
- При корректном вводе переменной выбора:
- с помощью оператора switch-case выбираем блок кода, который будет выполнен. Для каждого номера задачи реализован соответсвующий метод
```java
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
```

## Задача 1 — Имена и Человек
**Содержит две подзадачи:**
- 1.3 — Имена  
- 1.2 — Человек
### Меню подзадач
- Реализовано в методе `firstTask(scanner)`.  
- Пользователь выбирает подзадачу через оператор `switch-case`
```java
int choice = -1;
            do {
                System.out.println("\n=== Задача 1 ===");
                System.out.println("3.Имена");
                System.out.println("2.Человек");
                System.out.println("0. Назад в главное меню");
                System.out.print("Выберите задачу: ");
```
Если введено некорректное значение, выводится сообщение об ошибке
```java
            try {
                choice = scanner.nextInt();
                scanner.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Ошибка. Необходимо ввести номер задачи (целое число)" );
                scanner.nextLine();
                continue;
            }
```
При корректном вводе переменнтой выбора:
- С помощью оператора switch-case выбираем блок кода, который будет выполнен
```java
                switch (choice) {
                    case 3:
                        // Код для задачи 1.3
                    case 2:
                        // Код для задачи 1.2
                        break;
                    case 0:
                        System.out.println("Возврат в главное меню");
                        break;
                    default:
                        System.out.println("Ошибка выбора");
                }
            } while (choice != 0);
        }

```
## Задача 1.3 — Имена
#### Условие задачи
Создайте сущность Имя, которая описывается тремя параметрами: Фамилия, Личное имя,
Отчество. Имя может быть приведено к строковому виду, включающему традиционное
представление всех трех параметров: Фамилия Имя Отчество (например “Иванов Иван
Иванович”). Необходимо предусмотреть возможность того, что какой-либо из параметров может
быть не задан, и в этом случае он не учитывается при приведении к текстовому виду.

**Необходимо создать следующие имена:**  
- Клеопатра  
- Пушкин Александр Сергеевич  
- Маяковский Владимир
 
#### Решение
#### Задача реализована в классе Name 
- В кассе Name содержится три поля: surname, firstName, patronymic
- Поля описывают фамилию, имя и отчество соответственно
- Каждое из полей типа String и имеет модификатор доступа private
- Для каждого поля созданы сеттеры для инициализации полей
- Для каждого поля созданы геттеры для получения значения полей
```java
class Name{
    private String surname;
    private String firstName;
    private String patronymic;
```
#### Конструкторы класса `Name`

В классе реализованы **три конструктора** для удобной инициализации объектов:

1. **Конструктор с тремя параметрами** — для указания фамилии, имени и отчества:
```java
    public Name(String lastName, String firstName, String patronymic) {
        this.surname = lastName;
        this.firstName = firstName;
        this.patronymic = patronymic;
    }
```
2. **Конструктор с двумя параметрами** — для указания фамилии и имени (отчество будет null)
```java
    public Name(String lastName, String firstName) {
        this(lastName, firstName, null);
    }
```
3. **Конструктор с с одним параметром** — для указания только имени (фамилия и отчество будут null)
```java
    public Name(String firstName) {
        this(null, firstName, null);
    }
```
**Формирую строчку при помощи StringBuilder и метода в stringForFirstTask() в формате "Фамилия Имя Отчество"**
```java
    StringBuilder sb = new StringBuilder();
    public void stringForFirstTask(){
        if (surname != null && !surname.isEmpty()) {
            sb.append(surname);
        }

        if (firstName != null && !firstName.isEmpty()) {
            if (!sb.isEmpty()) sb.append(" ");
            sb.append(firstName);
        }

        if (patronymic != null && !patronymic.isEmpty()) {
            if (!sb.isEmpty()) sb.append(" ");
            sb.append(patronymic);
        }
    }
```
**Возвращаю представление объекта StringBilder в виде строки**
```java
    @Override
    public String toString() {
        return sb.toString();
    }
}
```
**В main создаются три объекта класса Name**
- Задаются значения полей
- В зависимости от количества полей, значения передаются в соответствующие конструторы в классе Name
- Вызывается метод stringForFirstTask() для каждого объекта
- Для каждого объекта печатаем его строковое представление
```java
Name cleopatra = new Name("Клеопатра");
Name pushkin = new Name("Пушкин", "Александр", "Сергеевич");
Name mayakovsky = new Name("Маяковский", "Владимир");

cleopatra.stringForFirstTask();
pushkin.stringForFirstTask();
mayakovsky.stringForFirstTask();

System.out.println(cleopatra);
System.out.println(pushkin);
System.out.println(mayakovsky);
```
## Задача 1.2 — Человек
#### Условие задачи
Человек.
Создайте сущность Человек, которая описывается:
- Имя: строка
- Рост: целое число
Может возвращать текстовое представление вида “Name, рост: height”, где Name и height это
переменная с именем и ростом.
Необходимо создать и вывести на экран следующих людей:
- Человек с именем “Клеопатра” и ростом 152
- Человек с именем “Пушкин ” и ростом 167
- Человек с именем “Владимир ” и ростом 189

#### Решение

### Задача реализована в классе Person
```java
public class Person {
    private String Name;
    private int height;
    public Person(String Name, int height){
        this.Name = Name;
        this.height = height;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getName() {
        return Name;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getHeight() {
        return height;
    }

    @Override
    public String toString() {
        return "Человек с именем " + getName() + " и ростом " + getHeight();
    }
}
```
## Задача 2 — Сотрудники и отделы

#### Условие задачи

Сотрудники и отделы
Создайте сущность Сотрудник, которая описывается именем (в строковой форме) и отделом, в
котором сотрудник работает, причем у каждого отдела есть название и начальник, который
также является Сотрудником. Сотрудник может быть приведен к текстовой форме вида: “Имя
работает в отделе Название, начальник которого Имя”. В случае если сотрудник является
руководителем отдела, то текстовая форма должна быть “Имя начальник отдела Название”.
**Необходимо выполнить следующие задачи:**
1. Создать Сотрудников Петрова, Козлова, Сидорова работающих в отделе IT.
2. Сделать Козлова начальником IT отдела.
3. Вывести на экран текстовое представление всех трех Сотрудников (у всех троих должен
оказаться один и тот же отдел и начальник).
---
#### Решение

### Задача реализована в классах Employee и Department
#### Класс Employee
**В классе содержатся два поля:**
- employeeName —  имя сотрудника
- department — название отдела
```java
public class Employee {
    private String employeeName;
    private Department department;
```
**В классе реализованы:**
- Конструктор с параметрами
- Геттеры и сеттеры для приватных полей
```java
public Employee(String employeeName, Department department) {
        this.employeeName = employeeName;
        this.department = department;
    }
```
- Метод toString для строкового представления объекта

```java
    @Override
    public String toString() {
        if (this.equals(department.getBossOfDepartment())) {
            return employeeName + " начальник отдела " + department.getDepartmentName();
        } else {
            return employeeName + " работает в отделе " + department.getDepartmentName() + ", начальник отдела " + department.getBossOfDepartment().getEmployeeName();
        }
    }
```
#### Класс Department
**В классе содержатся три поля:**
- departmentName — название отдела
- employeesInDepartment — список сотрудников отдела
- bossOfDepartment — начальник отдела
```java
public class Department {
    private String departmentName;
    private List<Employee> employeesInDepartment = new ArrayList<>();
    private Employee bossOfDepartment;
```
**В классе реализованы:**
- Конструктор с параметрами
- Геттеры и сеттеры для приватных полей 
```java
public Department(String departmentName) {
        this.departmentName = departmentName;
    }
```
- Метод для добавления сотрудников в список сотрудников отдела
```java
    public void addEmployeeToDepartment(Employee employee) {
        if (employee != null) {
            employeesInDepartment.add(employee);
        }
    }
```
- Метод для печати на экран сотрудников
```java
    public void printOfEmployees() {
        for (Employee e : employeesInDepartment) {
            System.out.println(e);
        }
    }
```
- Метод toString для строкового представления объекта
```java
    @Override
    public String toString() {
        return "Все сотрудники отдела " + departmentName + " : " + employeesInDepartment;
    }
}
```
**В main:в методе secondTask() создается:**
- объект класса Department 
- объекты класса Employee

**Далее: задаются значения полей классов**
- в список добавляются все сотрудники отдела
- назначается начальник отдела
**Печатаем текстовое представление всех сотрудников на экран**
```java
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
```
## Задача 3 — Сотрудники и отделы
#### Условие задачи
Измените решение, полученное в задаче 2.4 таким образом, чтобы имея ссылку на сотрудника,
можно было бы узнать список всех сотрудников этого отдела
#### Решение

**Для улучшения задачи:**
-Добавляю в класс Employee метод printColleagues()
-Метод печатает на экран всех коллег конкретного сотрудника
```java
public void printColleagues() {
        System.out.println("Сотрудники отдела " + department.getDepartmentName() + ":");
        for (Employee e : department.getEmployeesInDepartment()) {
            if (!e.equals(this)) {
                System.out.println(" - " + e.getEmployeeName());
            }
        }
```
**В классе main:в методе thirdTask()**
- Повторяется логика по созданию объектов из задачи 2
- По условию, мы имеем ссылку на сотрудника
- Выбираю при помощи random произвольного сотрудника
- По ссылке на выбранного сотрудника получаю доступ:
    - К отделу, в котором работает сотрудник
    - К списку всех сотрудников этого отдела через ссылку на отдел
```java
private static void thirdTask() {

        //Создание объектов классов Employee и Department

        System.out.println("Сотрудники IT отдела:");
        department.printOfEmployees();
        Random random = new Random();
        int randomIndex = random.nextInt(department.getEmployeesInDepartment().size());
        Employee randomEmployee = department.getEmployeesInDepartment().get(randomIndex);

        System.out.println("\nМы имеем ссылку на сотрудника по фамилии " + randomEmployee.getEmployeeName());
        System.out.println("Коллеги " + randomEmployee.getEmployeeName() + "а :");
        randomEmployee.printColleagues();
    }
```
## Задача 4 — Создаем Имена
#### Условие задачи
Измените сущность Имя из задачи 1.3. Новые требования включают:
-Имя можно создать указав только Личное имя
-Имя можно создать указав Личное имя и Фамилию.
-Имя можно создать указав все три параметра: Личное имя, Фамилию, Отчество.
Необходимо создать следующие имена:
1. Клеопатра
2. Александр Сергеевич Пушкин
3. Владимир Маяковский
4. Христофор Бонифатьевич (здесь Христофор это имя, а Бонифатьевич - фамилия)
#### Решение
Так как в задаче 1.3. уже предусмротрено создание объекта без параметров 
при помощи трёх видов конструкторов, логика задачи не изменится
**Для улучшения задачи:**
- Добавлю в класс Name метод stringForForthTask()
**Формирую строчку при помощи StringBuilder и метода в stringForFirstTask() в формате "Фамилия Имя Отчество"**
```java
public void stringForForthTask() {
        if (firstName != null && !firstName.isEmpty()) {
            sb.append(firstName);
        }

        if (patronymic != null && !patronymic.isEmpty()) {
            if (!sb.isEmpty()) sb.append(" ");
            sb.append(patronymic);
        }
        if (surname != null && !surname.isEmpty()) {
            if (!sb.isEmpty()) sb.append(" ");
            sb.append(surname);
        }
    }
```
**В классе main:в методе forthTask()**
- Повторяется логика по созданию объектов из задачи 1.3
- Вызывается метод stringForForthTask() для каждого объекта
- Для каждого объекта печатаем его строковое представление
private static void forthTask() {

        //Создание объектов класса Name

        cleopatraName.stringForForthTask();
        pushkinName.stringForForthTask();
        mayakovskyName.stringForForthTask();
        christoferName.stringForForthTask();

        System.out.println(cleopatraName);
        System.out.println(pushkinName);
        System.out.println(mayakovskyName);
        System.out.println(christoferName);
    }
## Задача 5 — Пистолет стреляет
#### Условие задачи
**Создайте сущность Пистолет, которая описывается следующим образом:**
- Имеет Количество патронов (целое число)
- Может быть создан с указанием начального количества патронов
- Может быть создан без указания начального количества патронов, в этом случае он
изначально заряжен пятью патронами.
- Может Стрелять, что приводит к выводу на экран текста “Бах!” в том случае, если
количество патронов больше нуля, иначе делает “Клац!”. После каждого выстрела (когда
вывелся “Бах!”) количество патронов уменьшается на один.
Создайте пистолет с тремя патронами и выстрелите из него пять раз.
#### Решение
#### Задача реализована в классе Gun
**В классе содержится одно поле:**
```java
public class Gun {
    private int bullets;
```
**В классе реализованы:**
- Конструктор с параметрами
- Конструктор по умолчанию
- Геттер и сеттер для приватного поля
```java
    public Gun(int numberOfCartridges){
        this.bullets = numberOfCartridges;
    }
    public Gun(){
        this.bullets = 5;
    }
```
-Метод shoot() для выстрела из пистолета
```java
    public void shoot() {
        if (bullets > 0) {
            System.out.println("Бах!");
            bullets--;
        } else {
            System.out.println("Клац!");
        }
    }
```
- Метод toString для строкового представления объекта
```java
   public String toString() {
        return "Количество пуль в пистолете: " + getBullets();
    }
```
**В классе main:в методе fifthTask()**
- Создается объект класса Gun с параметром 3
- Печатаем на экран текстовое представление объекта
- При помощи цикла for 5 раз вызываем метод shoot()
```java
private static void fifthTask(){
        Gun gun = new Gun(3);
        System.out.println(gun);
        for (int i = 0; i < 5; i++) {
            gun.shoot();
        }
    }
```
