package Assignment_10;

import java.util.Scanner;

public class Student extends Person {
    private String studentId;
    private String trainingResult;

    public Student() {
        super();
    }

    public Student(String fullName, java.util.Date dateOfBirth, String gender, int idNumber,
                   String studentId, String trainingResult) {
        super(fullName, dateOfBirth, gender, idNumber);
        this.studentId = studentId;
        this.trainingResult = trainingResult;
    }

    public void evaluateTraining() {
        System.out.println("Training result: " + trainingResult);
    }

    @Override
    public void inputInfo() {
        super.inputInfo();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter student ID: ");
        studentId = sc.nextLine();
        System.out.print("Enter training result: ");
        trainingResult = sc.nextLine();
    }

    @Override
    public void outputInfo() {
        super.outputInfo();
        System.out.println("Student ID: " + studentId);
        System.out.println("Training result: " + trainingResult);
    }
}



