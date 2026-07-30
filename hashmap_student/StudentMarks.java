import java.util.HashMap;

public class StudentMarks {

    HashMap<Integer, Integer> marksMap = new HashMap<>();

   
    public void addStudent(int roll, int marks) {
        marksMap.put(roll, marks);
        System.out.println("Student added.");
    }

    public void searchStudent(int roll) {
        if (marksMap.containsKey(roll)) {
            System.out.println("Marks: " + marksMap.get(roll));
        } else {
            System.out.println("Student not found.");
        }
    }

  
    public void updateStudent(int roll, int marks) {
        if (marksMap.containsKey(roll)) {
            marksMap.put(roll, marks);
            System.out.println("Marks updated.");
        } else {
            System.out.println("Student not found.");
        }
    }

   
    public void removeStudent(int roll) {
        if (marksMap.containsKey(roll)) {
            marksMap.remove(roll);
            System.out.println("Student removed.");
        } else {
            System.out.println("Student not found.");
        }
    }

   
    public void displayAll() {
        for (Integer roll : marksMap.keySet()) {
            System.out.println("Roll No: " + roll + " Marks: " + marksMap.get(roll));
        }
    }
}
