
public class Main {

    /** Returns the student with the highest GPA (null if array is empty). */
    static Student getTopStudent(Student[] arr) {
        Student top = null;
        for (Student s : arr) {
            if (s != null && (top == null || s.getGpa() > top.getGpa())) {
                top = s;
            }
        }
        return top;
    }

    /** Counts students with GPA >= 3.5. */
    static int countHonors(Student[] arr) {
        int count = 0;
        for (Student s : arr) {
            if (s != null && s.isHonors()) count++;
        }
        return count;
    }

    /** Sums credits of all students. */
    static int totalCredits(Student[] arr) {
        int total = 0;
        for (Student s : arr) {
            if (s != null) total += s.getCredits();
        }
        return total;
    }

    public static void main(String[] args) {
        // 1. Create students
        Student s1 = new Student("Aidar Nurlan", "S001", "Computer Science");
        Student s2 = new Student("Dana Serik", "S002", "Software Engineering");
        Student s3 = new Student("Marat Bek", "S003", "Data Science");
        Student s4 = new Student("Aruzhan Omar", "S004", "Cybersecurity");
        Student s5 = new Student("Timur Ali", "S005", "Computer Science");

        // 2. Modify GPA and credits
        s1.updateGPA(3.8);  s1.addCredits(60);
        s2.updateGPA(3.2);  s2.addCredits(45);
        s3.updateGPA(3.6);  s3.addCredits(75);
        s4.updateGPA(2.9);  s4.addCredits(30);
        s5.updateGPA(3.95); s5.addCredits(52);

        Student[] students = {s1, s2, s3, s4, s5};

        // 3. Print via toString()
        System.out.println("=== All Students ===");
        for (Student s : students) {
            System.out.println(s);
        }

        // 4. Course and composition
        Course course = new Course("Object-Oriented Programming", "Dr. Smith", 5);
        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
        }
        course.addStudent(s1, 10); // demonstrates error handling

        System.out.println("\n=== Course Info ===");
        System.out.println(course);
        System.out.println("Highest-credit student: " + course.highestCreditStudent());
        System.out.printf("Course average GPA: %.2f%n", course.courseAverageGPA());

        // 5. Array processing
        System.out.println("\n=== Array Processing ===");
        System.out.println("Top student: " + getTopStudent(students));
        System.out.println("Number of honors students: " + countHonors(students));
        System.out.println("Total credits earned: " + totalCredits(students));

        // 6. Invalid data handling
        System.out.println("\n=== Error Handling ===");
        try {
            s1.updateGPA(5.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}
