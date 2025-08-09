import java.util.*;

public class main {

    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        HashSet<Student> enrolledStudents = new HashSet<>();
        Map<Integer, Student> studentMap = new HashMap<>();

        students.add(0, new Student(101, "Mikhail", "Scammer"));
        students.add(1, new Student(102, "Verstappen", "F1 Driver"));
        students.add(2, new Student(103, "Hamilton", "Ferrari"));
        students.add(3, new Student(104, "John Cena", "WWE"));
        students.add(4, new Student(105, "Ash", "Trainer"));

        enrolledStudents.add(students.get(0));
        enrolledStudents.add(students.get(1));

        Student s = students.get(0);
        enrolledStudents.add(s);

        for (Student e: students) {
            studentMap.put(e.getStudentId(), e);
        }

        while (true) {
            System.out.println("-----Student Options-----");
            System.out.println("[1] Print Details of Students");
            System.out.println("[2] Remove a student from the list");
            System.out.println("[3] Check if a student is enrolled");
            System.out.println("[4] Print details of all enrolled students");
            System.out.println("[5] Print details by ID");
            System.out.println("[6] Add a new Student by index");
            System.out.println("-------------------------------");

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                for (Student e: students) {
                    System.out.println(e);
                }
            } else if (choice == 2) {
                System.out.println("Enter the index of the student: ");
                int index = scanner.nextInt();
                scanner.nextLine();
                students.remove(index);
            } else if (choice == 3) {
                System.out.println("Enter the index of the student you want to check: ");
                int index = scanner.nextInt();
                scanner.nextLine();

                if (enrolledStudents.contains(students.get(index))) {
                    System.out.println("Student is already enrolled");
                }
                else {
                    System.out.println("Not enrolled");
                }
            } else if (choice == 4) {
                for (Student e: enrolledStudents) {
                    System.out.println(e);
                }
            } else if (choice == 5) {
                System.out.println("Enter the ID of the student: ");
                int id = scanner.nextInt();
                scanner.nextLine();

                Student foundStudent = studentMap.get(id);

                if (foundStudent != null) {
                    System.out.println(foundStudent);
                }
                else {
                    System.out.println("Not found");
                }
            } else if (choice == 6) {
                System.out.println("Enter the index to add the new student: ");
                int idx = scanner.nextInt();
                scanner.nextLine();

                System.out.println("Enter student ID: ");
                int id = scanner.nextInt();
                scanner.nextLine();

                System.out.println("Enter student name: ");
                String name = scanner.nextLine();

                System.out.println("Enter major: ");
                String major = scanner.nextLine();

                if (idx >= 0 && idx <= students.size()) {
                    students.add(idx, new Student(id, name, major));
                    System.out.println("Student added at index " + idx);
                } else {
                    System.out.println("Invalid index.");
                }
            }


        }




    }
}
