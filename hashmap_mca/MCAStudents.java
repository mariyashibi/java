import java.util.HashMap;

public class MCAStudents {

    HashMap<String, Student> studentMap = new HashMap<>();
    int admissionCounter = 251;

    public void addStudent(String name, int age, int rank) {

        String admissionNo = "MCA" + admissionCounter;
        admissionCounter++;

        Student s = new Student(name, age, rank);
        studentMap.put(admissionNo, s);

        System.out.println("Student Added with Admission No: " + admissionNo);
    }

    public void searchStudent(String admissionNo) {

        if (studentMap.containsKey(admissionNo)) {
            Student s = studentMap.get(admissionNo);
            System.out.println("Admission No: " + admissionNo);
            s.display();
        } else {
            System.out.println("Student not found");
        }
    }

    public void removeStudent(String admissionNo) {

        if (studentMap.containsKey(admissionNo)) {
            studentMap.remove(admissionNo);
            System.out.println("Student removed");
        } else {
            System.out.println("Student not found");
        }
    }

    public void displayAll() {

        for (String key : studentMap.keySet()) {
            System.out.println("Admission No: " + key);
            studentMap.get(key).display();
            System.out.println();
        }
    }
}