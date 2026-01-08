public class Teacher extends Person {

    private final String subject;

    public Teacher(String name, int age, String subject) {
        super(name, age);   // super()
        this.subject = subject;
    }

    @Override
    public void work() {
        System.out.println("Teacher teaches");
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Subject: " + subject);
    }
}

