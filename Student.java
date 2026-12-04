
class Student {
    String name;
    int marks;
    int rollNumber;

    void displayInfo() {
        System.out.println("Student Details");
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("Roll Number: " + rollNumber);
    }

    public static void main(String[] args) {
        Student s1 = new Student();

        s1.name = "Sharmista";
        s1.marks = 90;
        s1.rollNumber = 101;

        s1.displayInfo();
    }
}
