package Assignment_10;

import java.util.Scanner;

public class Teacher extends Person {
    private String teacherId;
    private String emulationGrade;

    public Teacher() {
        super();
    }

    public Teacher(String fullName, java.util.Date dateOfBirth, String gender, int idNumber,
                   String teacherId, String emulationGrade) {
        super(fullName, dateOfBirth, gender, idNumber);
        this.teacherId = teacherId;
        this.emulationGrade = emulationGrade;
    }

    public void evaluateEmulation() {
        System.out.println("Emulation grade: " + emulationGrade);
    }

    @Override
    public void inputInfo() {
        super.inputInfo();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter teacher ID: ");
        teacherId = sc.nextLine();
        System.out.print("Enter emulation grade: ");
        emulationGrade = sc.nextLine();
    }

    @Override
    public void outputInfo() {
        super.outputInfo();
        System.out.println("Teacher ID: " + teacherId);
        System.out.println("Emulation grade: " + emulationGrade);
    }
}



