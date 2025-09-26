public class Student {
    private String name;
    private String studentId;

    // Constructor
    public Student(String name, String studentId) {
        this.name = name;
        this.studentId = studentId;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }
}
