import java.util.OptionalDouble;
import java.util.Scanner;

/*
  Entry point: uses StudentManager to add, edit, remove, list students and compute average.
 */
public class Main {
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n====================Menu=================== \n 1-Add 2-Edit 3-Remove 4-List 5-Avg 6-Exit");
            int choice = readInt(scanner, "Choice: ");

            switch (choice) {
                case 1:
                    System.out.print("ID: ");
                    String id = scanner.nextLine().trim();
                    System.out.print("Name: ");
                    String name = scanner.nextLine().trim();
                    int age = readInt(scanner, "Age: ");
                    double grade = readDouble(scanner, "Grade: ");
                    manager.addStudent(new Student(id, name, age, grade));
                    System.out.println("Added. Returning to menu");
                    break;

                case 2:
                    System.out.print("Edit ID: ");
                    Student edit = manager.findById(scanner.nextLine().trim());
                    if (edit == null) System.out.println("Not found.");
                    else {
                        System.out.print("New name: ");
                        edit.setName(scanner.nextLine().trim());
                        edit.setAge(readInt(scanner, "New age: "));
                        edit.setGrade(readDouble(scanner, "New grade: "));
                        System.out.println("Updated.");
                    }
                    break;

                case 3:
                    System.out.print("Remove ID: ");
                    boolean removed = manager.removeById(scanner.nextLine().trim());
                    System.out.println(removed ? "Removed. Returning to menu" : "Not found.");
                    break;

                case 4:
                    manager.listAll().forEach(System.out::println);
                    break;

                case 5:
                    OptionalDouble avg = manager.averageGrade();
                    System.out.println(avg.isPresent()
                            ? String.format("Average: %.2f", avg.getAsDouble())
                            : "No students.");
                    break;

                case 6:
                    System.out.println("Exiting."); scanner.close(); return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Integer.parseInt(sc.nextLine()); }
            catch (NumberFormatException e) {
                System.out.println("Enter a valid number.");
            }
        }
    }

    private static double readDouble(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Double.parseDouble(sc.nextLine()); }
            catch (NumberFormatException e) {
                System.out.println("Enter a valid number.");
            }
        }
    }
}