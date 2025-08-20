package Student;
public class Student {
    private String name;
    private int age;
    private double gpa;
    private String emailAddress;
    private String phoneNumber;
    
    private static int studentCount = 0;
    
    // Default constructor
    public Student() {
        this.name = "Unknown";
        this.age = 0;
        this.gpa = 0.0;
        this.emailAddress = "Not Provided";
        this.phoneNumber = "Not Provided";
        studentCount++;
    }
    
    // Parameterized constructor
    public Student(String name, int age, double gpa, String emailAddress, String phoneNumber) {
        this.name = name;
        this.age = age;
        this.gpa = gpa;
        if (!setEmailAddress(emailAddress)) {
            this.emailAddress = "Invalid Email";
        }
        if (!setPhoneNumber(phoneNumber)) {
            this.phoneNumber = "Invalid Phone";
        }
        studentCount++;
    }
    
    public Student(Student other) {
        this.name = other.name;
        this.age = other.age;
        this.gpa = other.gpa;
        this.emailAddress = other.emailAddress;
        this.phoneNumber = other.phoneNumber;
        studentCount++;
    }
    
    public boolean setEmailAddress(String emailAddress) {
        if (emailAddress != null && emailAddress.contains("@") && emailAddress.contains(".")) {
            this.emailAddress = emailAddress;
            return true;
        }
        return false;
    }
    
    public boolean setPhoneNumber(String phoneNumber) {
        if (phoneNumber != null && phoneNumber.matches("\\d{10}")) {
            this.phoneNumber = phoneNumber;
            return true;
        }
        return false;
    }
    
    public static int getStudentCount() {
        return studentCount;
    }
    
    public String toString() {
        return "Name: " + name + "\n" +
               "Age: " + age + "\n" +
               "GPA: " + gpa + "\n" +
               "Email: " + emailAddress + "\n" +
               "Phone: " + phoneNumber;
    }
}
