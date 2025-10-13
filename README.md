# ОБЪКТНО-ОРИЕНТИРОВАННОЕ ПРОГРАММИРОВАНИЕ
# ЛАБОРАТОРНАЯ РАБОТА №2
# Лабораторная работа №2 — Объектно-ориентированное программирование

## Оглавление
1. [Главное меню](#главное-меню)
2. [Задача 1 — Имена и Человек](#задача-1-имена-и-человек)

   * [Задача 1.3 — Имена](#задача-13-имена)
   * [Задача 1.2 — Человек](#задача-12-человек)
3. [Задача 2 — Сотрудники и отделы](#задача-2-сотрудники-и-отделы)
4. [Задача 3 — Сотрудники и отделы (список коллег)](#задача-3-сотрудники-и-отделы-список-коллег)
5. [Задача 4 — Создание имён (расширенная версия)](#задача-4-создание-имён-расширенная-версия)
6. [Задача 5 — Пистолет стреляет](#задача-5-пистолет-стреляет)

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
- При корректном вводе переменнтой выбора:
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

---

## Задачи и условия
### Задача 1 — Имена и Человек
**Содержит две подзадачи:**
- 1.3 — Имена  
- 1.2 — Человек
--------------------------------------------------------------------------------
### Меню подзадач
- Реализовано в методе `firstTask(scanner)`.  
- Пользователь выбирает подзадачу через оператор `switch-case`.  
- Если введено некорректное значение, выводится сообщение об ошибке.
```java
int choice = -1;
            do {
                System.out.println("\n=== Задача 1 ===");
                System.out.println("3.Имена");
                System.out.println("2.Человек");
                System.out.println("0. Назад в главное меню");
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
- При корректном вводе переменнтой выбора:
- С помощью оператора switch-case выбираем блок кода, который будет выполнен
```java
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

```
### Задача 1.3 — Имена
Создайте сущность Имя, которая описывается тремя параметрами: Фамилия, Личное имя,
Отчество. Имя может быть приведено к строковому виду, включающему традиционное
представление всех трех параметров: Фамилия Имя Отчество (например “Иванов Иван
Иванович”). Необходимо предусмотреть возможность того, что какой-либо из параметров может
быть не задан, и в этом случае он не учитывается при приведении к текстовому виду.

**Необходимо создать следующие имена:**  
- Клеопатра  
- Пушкин Александр Сергеевич  
- Маяковский Владимир  

**Задача реализована в классе Name**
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
- В классе созданы три конструктора :
- Конструтор с параметрами
```java
    public Name(String lastName, String firstName, String patronymic) {
        this.surname = lastName;
        this.firstName = firstName;
        this.patronymic = patronymic;
    }

    public Name(String lastName, String firstName) {
        this(lastName, firstName, null);
    }

    public Name(String firstName) {
        this(null, firstName, null);
    }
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

    @Override
    public String toString() {
        return sb.toString();
    }
}
```
-В классе main создаются три объекта класса Name
- Задаются значения полей
- В зависимости от количества полей, значения передаются в соответствующие конструторы в классе Name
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
