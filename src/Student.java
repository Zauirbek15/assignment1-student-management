public class Student {
    private String name;
    private int id;
    private String major;
    private double gpa;
    private int credits;

    public Student(String name, int id, String major) {
        this.name = name;
        this.id = id;
        this.major = major;
        this.gpa = 0.0;
        this.credits = 0;
    }

    public String getName() {
        return name;
    }
    public int getId() {
        return id;
    }
    public String getMajor() {
        return major;
    }
    public double getGpa() {
        return gpa;
    }
    public int getCredits() {
        return credits;
    }


    public void setName(String name) {
        if (name != null && !name.isEmpty()) {
            this.name = name;
        } else {
            System.out.println("Invalid name");
        }
    }

    public void setId(int id) {
        if (id > 0) {
            this.id = id;
        } else {
            System.out.println("Invalid ID: " + id);
        }
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public void setGpa(double gpa) {
        if (gpa >= 0.0 && gpa <= 4.0) {
            this.gpa = gpa;
        } else {
            System.out.println("Invalid GPA: " + gpa);
        }
    }

    public void setCredits(int credits) {
        if (credits >= 0) {
            this.credits = credits;
        } else {
            System.out.println("Invalid credits: " + credits);
        }
    }

    // Increases credits (only positive values)
    public void addCredits(int c) {
        if (c > 0) {
            credits += c;
        } else {
            System.out.println("Credits to add must be positive");
        }
    }

    // Sets new GPA using setter validation
    public void updateGPA(double newGPA) {
        setGpa(newGPA);
    }
    // Returns true if GPA is 3.5 or higher
    public boolean isHonors() {
        return gpa >= 3.5;
    }
    // Returns student information as text
    public String toString() {
        return "Student: " + name + ", ID: " + id + ", Major: " + major
                + ", GPA: " + gpa + ", Credits: " + credits;
    }
}