package Assignment_10;

import java.util.ArrayList;

public class PersonList {
    private ArrayList<Person> peopleList;

    public PersonList() {
        peopleList = new ArrayList<>();
    }

    public void addPerson(Person p) {
        peopleList.add(p);
    }

    public void displayList() {
        for (Person p : peopleList) {
            System.out.println("---------------");
            p.outputInfo();
        }
    }
}



