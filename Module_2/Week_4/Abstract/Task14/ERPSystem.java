package Module_2.Week_4.Abstract.Task14;

public class ERPSystem {
    User []memory = new User[1000];
    int sizeOfUsers = 0;

    void addUser(User u) {
        memory[sizeOfUsers] = u;
        sizeOfUsers++;
    }

    void printTeacher() {
        for (int i = 0; i < sizeOfUsers; i++) {
            if(memory[i] instanceof Teacher) {
                System.out.println(memory[i].getUserData());
            }
        }
    }

    void printStudent(){
        for (int i = 0; i < sizeOfUsers; i++) {
            if(memory[i] instanceof Student) {
                System.out.println(memory[i].getUserData());
            }
        }
    }

    void printUser(int index){
        if (index >= 0 && index < sizeOfUsers) {
            System.out.println(memory[index].getUserData());
        } else {
            System.out.println("No such user in this index");
        }
    }
}
