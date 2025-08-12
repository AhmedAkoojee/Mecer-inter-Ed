import java.util.ArrayList;
import java.util.OptionalDouble;

/*
 Holds and manages Student objects.
 Prevents duplicates by checking ID uniqueness before adding.
 */
public class StudentManager {
    private ArrayList<Student> students = new ArrayList<>();



     //  Adds a new student only if the ID isn't already used.
     //      @throws IllegalArgumentException if duplicate ID is found.
    public void addStudent(Student s) {
        if (findById(s.getId()) != null) {
            throw new IllegalArgumentException("Duplicate ID: " + s.getId());
        }
        students.add(s);
    }

    public Student findById(String id) {
        for (Student s : students) {
            if (s.getId().equals(id)) return s;
        }
        return null;
    }

    public boolean removeById(String id) {
        Student s = findById(id);
        if (s != null) {
            students.remove(s);
            return true;
        }
        return false;
    }

    public ArrayList<Student> listAll() {
        return students;
    }

    public OptionalDouble averageGrade() {
        return students.stream()
                .mapToDouble(Student::getGrade)
                .average();
    }
}

