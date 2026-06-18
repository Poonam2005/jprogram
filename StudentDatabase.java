import java.io.*;

class Student {
    String id, name, rollNo, studentClass, marks, address;
    
    public Student(String id, String name, String rollNo, String studentClass, String marks, String address) {
        this.id = id;
        this.name = name;
        this.rollNo = rollNo;
        this.studentClass = studentClass;
        this.marks = marks;
        this.address = address;
    }
}

class StudentDatabase {
  String DATABASE_FILE = "students.txt";

    // Make these methods static to call them from main
    void createDatabase() throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(DATABASE_FILE));
        writer.write("1 John 101 10th 85 123 Street");
        writer.newLine();
        writer.write("2 Alice 102 10th 90 456 Avenue");
        writer.newLine();
        writer.write("3 Bob 103 10th 75 789 Boulevard");
        writer.newLine();
        writer.close();
        System.out.println("Database created.");
    }

     void displayDatabase() throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(DATABASE_FILE));
        System.out.println("Student Records:");
        String line;
        while ((line = reader.readLine()) != null) {
            System.out.println(line);
        }
        reader.close();
    }

    // Main Method
    public static void main(String[] args) throws IOException {
        StudentDatabase s1=new StudentDatabase();
        s1.createDatabase();  // Create database with predefined data
        s1.displayDatabase(); // Display the data
    }
}
