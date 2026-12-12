public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int size) {
        this.courseName = courseName;
        this.instructor = instructor;
        if (size > 0) {
            this.students = new Student[size];
        } else {
            System.out.println("Invalid size: " + size);
            this.students = new Student[1];
        }
    }

    public String getCourseName() {
        return courseName;
    }
    public String getInstructor() {
        return instructor;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }
    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    // Inserts student into array, checks index and null
    public void addStudent(Student s, int index) {
        if (s == null) {
            System.out.println("Student cannot be null");
        } else if (index < 0 || index >= students.length) {
            System.out.println("Invalid index: " + index);
        } else {
            students[index] = s;
        }
    }

    // Returns average GPA, skips empty places
    public double courseAverageGPA() {
        double sum = 0;
        int count = 0;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                sum += students[i].getGpa();
                count++;
            }
        }
        if (count == 0) {
            return 0.0;
        }
        return sum / count;
    }

    // Returns student with maximum credits
    public Student highestCreditStudent() {
        Student best = null;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                if (best == null || students[i].getCredits() > best.getCredits()) {
                    best = students[i];
                }
            }
        }
        return best;
    }


    // Returns course summary
    public String toString() {
        String result = "Course: " + courseName + ", Instructor: " + instructor + "\n";
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                result += "  " + students[i] + "\n";
            }
        }
        result += String.format("Average GPA: %.2f", courseAverageGPA());
        return result;
    }
}