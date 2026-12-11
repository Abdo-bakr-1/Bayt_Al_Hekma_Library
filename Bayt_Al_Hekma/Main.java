import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            printMenu();
            int choice = readInt(scanner, "Choose an option ");
            if (choice == -2) {
                break;
            }
            if (choice == 0) {
                System.out.println("Goodbye");
                break;
            }

            switch (choice) {
                case 1 -> addItem(library, scanner);
                case 2 -> registerMember(library, scanner);
                case 3 -> library.displayItems();
                case 4 -> library.displayMembers();
                case 5 -> borrowItem(library, scanner);
                case 6 -> returnItem(library, scanner);
                case -1 -> { }
                default -> System.out.println("Invalid option choose 0 to 6");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\nBayt Al Hekma Library");
        System.out.println("1 Add item");
        System.out.println("2 Register member");
        System.out.println("3 Display items");
        System.out.println("4 Display members");
        System.out.println("5 Borrow item");
        System.out.println("6 Return item");
        System.out.println("0 Exit");
    }

    private static void addItem(Library library, Scanner scanner) {
        if (!library.hasItemSpace()) {
            System.out.println("Catalogue is full");
            return;
        }

        System.out.println("1 Book  2 Magazine  3 DVD");
        int type = readPositiveInt(scanner, "Item type ");
        if (type == -1) return;
        if (type > 3) {
            System.out.println("Invalid item type");
            return;
        }

        int id = readPositiveInt(scanner, "Catalogue ID ");
        if (id == -1) return;
        if (library.findItem(id) != null) {
            System.out.println("Item ID " + id + " already exists");
            return;
        }

        String title = readText(scanner, "Title ");
        if (title == null) return;

        LibraryItem item;
        if (type == 1) {
            String author = readText(scanner, "Author ");
            if (author == null) return;
            item = new Book(id, title, author);
        } else if (type == 2) {
            int issue = readPositiveInt(scanner, "Issue number ");
            if (issue == -1) return;
            item = new Magazine(id, title, issue);
        } else {
            int duration = readPositiveInt(scanner, "Duration in minutes ");
            if (duration == -1) return;
            item = new DVD(id, title, duration);
        }

        if (library.addItem(item)) {
            System.out.println("Added " + item.getSummary());
        }
    }

    private static void registerMember(Library library, Scanner scanner) {
        if (!library.hasMemberSpace()) {
            System.out.println("Member register is full");
            return;
        }

        System.out.println("1 Student  2 Teacher");
        int type = readPositiveInt(scanner, "Member type ");
        if (type == -1) return;
        if (type > 2) {
            System.out.println("Invalid member type");
            return;
        }

        int id = readPositiveInt(scanner, "Membership ID ");
        if (id == -1) return;
        if (library.findMember(id) != null) {
            System.out.println("Member ID " + id + " already exists");
            return;
        }

        String name = readText(scanner, "Name ");
        if (name == null) return;

        Member member;
        if (type == 1) {
            int grade = readPositiveInt(scanner, "Grade 1 to 12 ");
            if (grade == -1) return;
            if (grade > 12) {
                System.out.println("Grade must be between 1 and 12");
                return;
            }
            member = new Student(id, name, grade);
        } else {
            String department = readText(scanner, "Department ");
            if (department == null) return;
            member = new Teacher(id, name, department);
        }

        if (library.registerMember(member)) {
            System.out.println("Registered " + member.getSummary());
        }
    }

    private static void borrowItem(Library library, Scanner scanner) {
        int memberId = readPositiveInt(scanner, "Member ID ");
        if (memberId == -1) return;
        int itemId = readPositiveInt(scanner, "Item ID ");
        if (itemId == -1) return;

        if (library.borrowItem(memberId, itemId)) {
            System.out.println("Item " + itemId + " borrowed by member " + memberId);
        }
    }

    private static void returnItem(Library library, Scanner scanner) {
        int memberId = readPositiveInt(scanner, "Member ID ");
        if (memberId == -1) return;
        int itemId = readPositiveInt(scanner, "Item ID ");
        if (itemId == -1) return;
        int daysLate = readInt(scanner, "Days late ");
        if (daysLate < 0) return;

        double fee = library.returnItem(memberId, itemId, daysLate);
        if (fee >= 0) {
            System.out.printf("Late fee EGP %.2f%n", fee);
        }
    }

    private static int readInt(Scanner scanner, String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) return -2;
        try {
            int value = Integer.parseInt(scanner.nextLine().trim());
            if (value < 0) {
                System.out.println("Number cannot be negative");
                return -1;
            }
            return value;
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number");
            return -1;
        }
    }

    private static int readPositiveInt(Scanner scanner, String prompt) {
        int value = readInt(scanner, prompt);
        if (value < 0) return -1;
        if (value == 0) {
            System.out.println("Number must be greater than 0");
            return -1;
        }
        return value;
    }

    private static String readText(Scanner scanner, String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) return null;
        String input = scanner.nextLine().trim();
        if (input.isBlank()) {
            System.out.println("Text cannot be blank");
            return null;
        }
        return input;
    }
}
