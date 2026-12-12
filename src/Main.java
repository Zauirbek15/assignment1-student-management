public class Main {

    public static void main(String[] args) {

        Student s1 = new Student("Aruzhan", 1001, "Software Engineering");
        Student s2 = new Student("Dias", 1002, "Computer Science");
        Student s3 = new Student("Madina", 1003, "Big Data");
        Student s4 = new Student("Nursultan", 1004, "Cybersecurity");
        Student s5 = new Student("Zauirbek", 1005, "Software Engineering");


        s1.updateGPA(3.8); s1.addCredits(60);
        s2.updateGPA(3.2); s2.addCredits(45);
        s3.updateGPA(3.9); s3.addCredits(75);
        s4.updateGPA(2.7); s4.addCredits(30);
        s5.updateGPA(3.5); s5.addCredits(50);


        System.out.println("=== Students ===");
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);
        System.out.println(s5);

        Course course = new Course("Object-Oriented Programming", "Aidana Aidynkyzy", 5);
        course.addStudent(s1, 0);
        course.addStudent(s2, 1);
        course.addStudent(s3, 2);
        course.addStudent(s4, 3);
        course.addStudent(s5, 4);

        System.out.println("\n=== Course ===");
        System.out.println(course);
        System.out.println("Highest credit student: " + course.highestCreditStudent());
        System.out.printf("Average GPA: %.2f%n", course.courseAverageGPA());


        System.out.println("\n=== Error handling ===");
        s1.updateGPA(5.0);
        s1.addCredits(-10);
        course.addStudent(s1, 10);


        Student[] arr = {s1, s2, s3, s4, s5};

        System.out.println("\n=== Array processing ===");
        System.out.println("Top student: " + getTopStudent(arr));
        System.out.println("Honors students: " + countHonors(arr));
        System.out.println("Total credits: " + totalCredits(arr));
    }

    // Returns student with highest GPA
    public static Student getTopStudent(Student[] arr) {
        Student top = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i].getGpa() > top.getGpa()) {
                top = arr[i];
            }
        }
        return top;
    }

    // Counts students with GPA >= 3.5
    public static int countHonors(Student[] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].isHonors()) {
                count++;
            }
        }
        return count;
    }

    // Returns sum of all credits
    public static int totalCredits(Student[] arr) {
        int total = 0;
        for (int i = 0; i < arr.length; i++) {
            total += arr[i].getCredits();
        }
        return total;
    }
}