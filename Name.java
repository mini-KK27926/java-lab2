package lab2;

//Задача 1.3
//Имена.
//Создайте сущность Имя, которая описывается тремя параметрами: Фамилия, Личное имя,
//Отчество. Имя может быть приведено к строковому виду, включающему традиционное
//представление всех трех параметров: Фамилия Имя Отчество (например “Иванов Иван
//Иванович”). Необходимо предусмотреть возможность того, что какой-либо из параметров может
//быть не задан, и в этом случае он не учитывается при приведении к текстовому виду.
//Необходимо создать следующие имена:
// Клеопатра
// Пушкин Александр Сергеевич
// Маяковский Владимир
//Обратите внимание, что при выводе на экран, не заданные параметры никак не участвуют в
//образовании строки.

// Задача 4
//Создаем Имена.
//Измените сущность Имя из задачи 1.3. Новые требования включают:
// Имя можно создать указав только Личное имя
// Имя можно создать указав Личное имя и Фамилию.
// Имя можно создать указав все три параметра: Личное имя, Фамилию, Отчество.
//Необходимо создать следующие имена:
//1. Клеопатра
//2. Александр Сергеевич Пушкин
//3. Владимир Маяковский
//4. Христофор Бонифатьевич (здесь Христофор это имя, а Бонифатьевич - фамилия)
class Name{
    private String surname;
    private String firstName;
    private String patronymic;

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
