package Module_2.Week_4.Abstract.Task14;

public class Main {
    public static void main(String[] args) {
        ERPSystem erpSystem1 = new ERPSystem();
        erpSystem1.addUser(new Student(1, "kamila@mail.ru", "kami15489", "Kamila", "Madi", "IT1-2018", 2));
        erpSystem1.addUser(new Student(2, "james@mail.ru", "james598", "James", "Jamesov", "IT1-2018", 2.3));
        erpSystem1.addUser(new Student(4, "madi@mail.ru", "madi9875", "Madi", "Madiev", "IT1-2018", 2));
        erpSystem1.addUser(new Student(4, "kamila@mail.ru", "kami15489", "Kamila", "Madi", "IT1-2018", 2));
        erpSystem1.addUser(new Student(5, "oliver@mail.ru", "oliver4785", "Oliver", "Jack", "IT1-2018", 3.4));

        System.out.println("Received data about users -> ");
        erpSystem1.printStudent();
        System.out.println("Find user by index");
        erpSystem1.printUser(15);
    }
}
