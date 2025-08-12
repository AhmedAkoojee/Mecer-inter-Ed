
public class Student {
    //Instance variables
    private String id;
    private String name;
    private int age;
    private double grade;
//parameterized constructor
    public Student(String id, String name, int age, double grade) {
        this.id = id;
        this.name = name;
        this.age = age;
        setGrade(grade);  // Enforce validation here
    }

    public String getId() {

        return id;
    }
    public String getName() {

        return name;
    }
    public void setName(String name) {

        this.name = name;
    }
    public int getAge() {

        return age;
    }
    public void setAge(int age) {

        this.age = age;
    }

// setter which throws exception for a grade being over 100
    public void setGrade(double grade) {
        if (grade < 0.0 || grade > 100.0) {
            throw new IllegalArgumentException("Grade must be between 0 and 100.");
        }
        this.grade = grade;
    }

    public double getGrade() {
        return grade;
    }

    @Override
    public String toString() {
        return String.format("[ID:%s | Name:%s | Age:%d | Grade:%.2f]",
                id, name, age, grade);
    }
}


