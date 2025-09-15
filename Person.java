package Assignment_10;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class Person {
    protected String fullName;
    protected Date dateOfBirth;
    protected String gender;
    protected int idNumber;

    public Person() {}

    public Person(String fullName, Date dateOfBirth, String gender, int idNumber) {
        this.fullName = fullName;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.idNumber = idNumber;
    }

    public void inputInfo() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter full name: ");
        fullName = sc.nextLine();

        System.out.print("Enter date of birth (dd/MM/yyyy): ");
        String dob = sc.nextLine();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        try {
            dateOfBirth = sdf.parse(dob);
        } catch (ParseException e) {
            try {
                dateOfBirth = sdf.parse("01/01/2000");
            } catch (ParseException ex) {
            }
        }

        System.out.print("Enter gender: ");
        gender = sc.nextLine();

        System.out.print("Enter ID number: ");
        idNumber = Integer.parseInt(sc.nextLine());
    }

    public void outputInfo() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        System.out.println("Full name: " + fullName);
        System.out.println("Date of birth: " + sdf.format(dateOfBirth));
        System.out.println("Gender: " + gender);
        System.out.println("ID Name: " +idNumber);
    }
}
