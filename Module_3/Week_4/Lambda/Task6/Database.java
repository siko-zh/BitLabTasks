package Module_3.Week_4.Lambda.Task6;

import java.util.ArrayList;
import java.util.List;

public class Database {
    private List<Person> personList = new ArrayList<>();

    void addPerson(Person person){
        personList.add(person);
    }

    void printYoungPeopleNames() {
        Sort sortByAge = (personsList) -> {
            List<Person> sortedList = new ArrayList<>();

            for (int i = 0; i < personsList.size(); i++) {
                if(personsList.get(i).getAge() >= 18 && personsList.get(i).getAge() <= 30) {
                    sortedList.add(personsList.get(i));
                }
            }

            return sortedList;
        };

        Sort sortByName = (personsList) -> {
            for (int i = 0; i < personsList.size(); i++) {
                for (int j = i + 1; j < personsList.size(); j++) {
                    if(personsList.get(i).getName().charAt(0) > personsList.get(j).getName().charAt(0)) {
                        String temp = personsList.get(i).getName();
                        personsList.get(i).setName(personsList.get(j).getName());
                        personsList.get(j).setName(temp);
                    }
                }
            }
            return personsList;
        };


        List<Person> sortedList = new ArrayList<>(sortByName.sort((ArrayList<Person>) sortByAge.sort((ArrayList<Person>) personList)));

        for (Person p : sortedList) {
            System.out.println(p.getName());
        }

    }
}
