package Zadanie_3;

// Дополните объявление класса Contact
abstract class Contact{
    // Класс должен содержать одно полe - имя пользователя name
       protected String name;

    // И два метода - sendMessage() для отправки сообщения и print() для печати информации о контакте
    public abstract void sendMessage();
    public abstract void print();

}


