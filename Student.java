public class Student {
    private int id;
    private String name;
    private int age;
    private String course;
    private double marks;

    public Student(int id, String name, int age, String course, double marks) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
        this.marks = marks;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getCourse() { return course; }
    public double getMarks() { return marks; }

    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setCourse(String course) { this.course = course; }
    public void setMarks(double marks) { this.marks = marks; }

    @Override
    public String toString() {
        return String.format("ID: %-5d | Name: %-20s | Age: %-3d | Course: %-15s | Marks: %.2f",
                id, name, age, course, marks);
    }

    // CSV format for file persistence
    public String toCSV() {
        return id + "," + name + "," + age + "," + course + "," + marks;
    }

    public static Student fromCSV(String line) {
        String[] parts = line.split(",", 5);
        return new Student(
                Integer.parseInt(parts[0].trim()),
                parts[1].trim(),
                Integer.parseInt(parts[2].trim()),
                parts[3].trim(),
                Double.parseDouble(parts[4].trim())
        );
    }
}
