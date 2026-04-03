class Student {
    int id;
    String name;

    // Constructor
    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Override toString() method
    public String toString() {
        return "Student ID: " + id + ", Name: " + name;
    }

    public static void main(String[] args) {
        // Create object
        Student s1 = new Student(101, "Tanmay");

        // Display object details
        System.out.println(s1);  // calls toString()
    }
}