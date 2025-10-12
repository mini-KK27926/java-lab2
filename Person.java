package lab2;

//Задача 1.2
//Человек.
//Создайте сущность Человек, которая описывается:
// Имя: строка
// Рост: целое число
//Может возвращать текстовое представление вида “Name, рост: height”, где Name и height это
//переменная с именем и ростом.
//Необходимо создать и вывести на экран следующих людей:
// Человек с именем “Клеопатра” и ростом 152
// Человек с именем “Пушкин ” и ростом 167
// Человек с именем “Владимир ” и ростом 189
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
