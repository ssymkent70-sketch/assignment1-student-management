/**
 * Represents a course that contains an array of Student objects (composition).
 */
public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("Course size must be positive.");
        }
        this.courseName = courseName;
        this.instructor = instructor;
        this.students = new Student[size];
    }

    public String getCourseName() { return courseName; }
    public String getInstructor() { return instructor; }

    /** Inserts a student at the given index with error handling. */
    public void addStudent(Student s, int index) {
        if (s == null) {
            System.out.println("Error: cannot add a null student.");
            return;
        }
        if (index < 0 || index >= students.length) {
            System.out.println("Error: invalid index " + index
                    + ". Valid range is 0.." + (students.length - 1));
            return;
        }
        students[index] = s;
    }

    /** Average GPA of all enrolled students (empty slots are skipped). */
    public double courseAverageGPA() {
        double sum = 0;
        int count = 0;
        for (Student s : students) {
            if (s != null) {
                sum += s.getGpa();
                count++;
            }
        }
        return count == 0 ? 0.0 : sum / count;
    }

    /** Returns the student with the maximum credits, or null if the course is empty. */
    public Student highestCreditStudent() {
        Student best = null;
        for (Student s : students) {
            if (s != null && (best == null || s.getCredits() > best.getCredits())) {
                best = s;
            }
        }
        return best;
    }

    @Override
    public String toString() {
        int count = 0;
        for (Student s : students) {
            if (s != null) count++;
        }
        return "Course{name='" + courseName + "', instructor='" + instructor
                + "', enrolled=" + count + "/" + students.length + "}";
    }
}