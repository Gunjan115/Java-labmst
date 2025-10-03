import java.util.*;

// Custom Exception for Empty Student List
class EmptyListException extends Exception {
    public EmptyListException(String message) {
        super(message);
    }
}

public class Main {
    private ArrayList<String> students = new ArrayList<>();

    // --- Student List Methods ---
    public void addName(String name) {
        students.add(name);
    }

    public void removeName(String name) {
        students.remove(name);
    }

    public void displayNames() throws EmptyListException {
        if (students.isEmpty()) {
            throw new EmptyListException("The student list is empty.");
        }
        Collections.sort(students);
        System.out.println("\nStudent Names in Alphabetical Order:");
        for (String s : students) {
            System.out.println(s);
        }
    }

    // --- Average Calculation Method ---
    public void calculateAverage() {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.println("\nEnter numbers (type 'done' to finish):");
        while (true) {
            String input = sc.next();
            if (input.equalsIgnoreCase("done")) {
                break;
            }
            try {
                int num = Integer.parseInt(input);
                numbers.add(num);
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid input, please enter a valid integer.");
            }
        }

        try {
            if (numbers.isEmpty()) {
                throw new ArithmeticException("Cannot calculate average: list is empty.");
            }
            double sum = 0;
            for (int n : numbers) sum += n;
            double avg = sum / numbers.size();
            System.out.println("Average: " + avg);
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // --- Main Menu ---
    public static void main(String[] args) {
        CombinedProgram cp = new CombinedProgram();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Display Students");
            System.out.println("4. Calculate Average of Numbers");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter name to add: ");
                    cp.addName(sc.nextLine());
                    break;
                case 2:
                    System.out.print("Enter name to remove: ");
                    cp.removeName(sc.nextLine());
                    break;
                case 3:
                    try {
                        cp.displayNames();
                    } catch (EmptyListException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 4:
                    cp.calculateAverage();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
