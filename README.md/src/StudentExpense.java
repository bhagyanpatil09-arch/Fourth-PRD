
import java.util.Scanner;

public class StudentExpense {

    // Instance Variables
    String studentName;
    double dailyBudget;
    double foodExpense;
    double travelExpense;
    double studyExpense;
    double otherExpense;

    // 1. Calculate and return the total amount spent
    public double calculateTotalExpense() {
        return foodExpense + travelExpense + studyExpense + otherExpense;
    }

    // 2. Calculate and return the amount remaining after all expenses
    public double calculateRemainingAmount() {
        return dailyBudget - calculateTotalExpense();
    }

    // 3. Check whether the student’s total expense is within the available daily budget
    public boolean isWithinBudget() {
        if (calculateTotalExpense() <= dailyBudget) {
            return true;
        } else {
            return false;
        }
    }

    // 4. Calculate how much the student has spent above the daily budget
    public double calculateExceededAmount() {
        if (calculateTotalExpense() > dailyBudget) {
            return calculateTotalExpense() - dailyBudget;
        } else {
            return 0.0;
        }
    }

    // 5. Return a suitable message based on the student’s expense status
    public String getBudgetStatus() {
        double totalExpense = calculateTotalExpense();

        if (totalExpense < dailyBudget) {
            return "Within Budget";
        } else if (totalExpense == dailyBudget) {
            return "Budget Fully Used";
        } else {
            return "Budget Exceeded";
        }
    }

    // 6. Display the complete expense report
    public void displayExpenseReport() {
        System.out.println("---------- DAILY EXPENSE REPORT ----------");
        System.out.println("Student Name      : " + studentName);
        System.out.println("Daily Budget      : " + dailyBudget);
        System.out.println("Food Expense      : " + foodExpense);
        System.out.println("Travel Expense    : " + travelExpense);
        System.out.println("Study Expense     : " + studyExpense);
        System.out.println("Other Expense     : " + otherExpense);
        System.out.println("Total Expense     : " + calculateTotalExpense());

        if (isWithinBudget()) {
            System.out.println("Remaining Amount  : " + calculateRemainingAmount());
        } else {
            System.out.println("Exceeded Amount   : " + calculateExceededAmount());
        }

        System.out.println("Budget Status     : " + getBudgetStatus());
        System.out.println("------------------------------------------");
    }

    // Main Method Requirements
    public static void main(String[] args) {
        // 1. Create a Scanner object
        Scanner scanner = new Scanner(System.in);

        // 2. Create an object of the StudentExpense class
        StudentExpense student = new StudentExpense();

        // 3-8. Ask the user to enter the details and 
        // 9. Store the entered values in the instance variables
        System.out.print("Enter student name: ");
        student.studentName = scanner.nextLine();

        System.out.print("Enter daily budget: ");
        student.dailyBudget = scanner.nextDouble();

        System.out.print("Enter food expense: ");
        student.foodExpense = scanner.nextDouble();

        System.out.print("Enter travel expense: ");
        student.travelExpense = scanner.nextDouble();

        System.out.print("Enter study expense: ");
        student.studyExpense = scanner.nextDouble();

        System.out.print("Enter other expense: ");
        student.otherExpense = scanner.nextDouble();

        System.out.println();

        // 10. Call displayExpenseReport() using the object
        student.displayExpenseReport();

        // 11. Close the Scanner
        scanner.close();
    }
}
