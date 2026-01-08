public class Student extends Person {

    private final double gpa;

    public Student(String name, int age, double gpa) {
        super(name, age);   // super()
        this.gpa = gpa;
    }

    @Override
    public void work() {
        System.out.println("Student studies");
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("GPA: " + gpa);
    }
}
