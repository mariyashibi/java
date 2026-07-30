public class Student {

    String name;
    int age;
    int rank;

    public Student(String name, int age, int rank) {
        this.name = name;
        this.age = age;
        this.rank = rank;
    }

    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Rank: " + rank);
    }
}