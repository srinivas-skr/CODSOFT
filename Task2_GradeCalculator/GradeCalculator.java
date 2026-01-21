import java.util.Scanner;

/**
 * CODSOFT Java Internship - Task 2
 * STUDENT GRADE CALCULATOR
 * 
 * Features:
 * - Input marks for multiple subjects
 * - Calculate total marks
 * - Calculate average percentage
 * - Assign grades based on percentage
 * - Display detailed results
 * 
 * @author Vikas
 */
public class GradeCalculator {
    
    private Scanner scanner;
    private String[] subjectNames;
    private int[] marks;
    private int numberOfSubjects;
    private int totalMarks;
    private double averagePercentage;
    private String grade;
    
    public GradeCalculator() {
        scanner = new Scanner(System.in);
    }
    
    /**
     * Main method to run the calculator
     */
    public void run() {
        printWelcomeBanner();
        
        boolean continueCalculating = true;
        
        while (continueCalculating) {
            getNumberOfSubjects();
            initializeArrays();
            getSubjectDetails();
            calculateResults();
            displayResults();
            
            System.out.print("\n🔄 Calculate grades for another student? (yes/no): ");
            String response = scanner.next().toLowerCase();
            continueCalculating = response.equals("yes") || response.equals("y");
        }
        
        System.out.println("\n👋 Thank you for using Grade Calculator!");
        scanner.close();
    }
    
    /**
     * Get number of subjects from user
     */
    private void getNumberOfSubjects() {
        System.out.print("\n📚 Enter the number of subjects: ");
        while (!scanner.hasNextInt()) {
            System.out.print("❌ Invalid input! Please enter a number: ");
            scanner.next();
        }
        numberOfSubjects = scanner.nextInt();
        
        while (numberOfSubjects <= 0) {
            System.out.print("❌ Please enter a positive number: ");
            numberOfSubjects = scanner.nextInt();
        }
    }
    
    /**
     * Initialize arrays based on number of subjects
     */
    private void initializeArrays() {
        subjectNames = new String[numberOfSubjects];
        marks = new int[numberOfSubjects];
        totalMarks = 0;
    }
    
    /**
     * Get subject names and marks from user
     */
    private void getSubjectDetails() {
        scanner.nextLine(); // Clear buffer
        
        System.out.println("\n" + "-".repeat(40));
        System.out.println("📝 Enter subject details:");
        System.out.println("-".repeat(40));
        
        for (int i = 0; i < numberOfSubjects; i++) {
            System.out.print("\nSubject " + (i + 1) + " name: ");
            subjectNames[i] = scanner.nextLine();
            
            System.out.print("Marks obtained in " + subjectNames[i] + " (out of 100): ");
            while (!scanner.hasNextInt()) {
                System.out.print("❌ Invalid input! Please enter marks: ");
                scanner.next();
            }
            marks[i] = scanner.nextInt();
            
            // Validate marks range
            while (marks[i] < 0 || marks[i] > 100) {
                System.out.print("❌ Marks must be between 0 and 100. Enter again: ");
                marks[i] = scanner.nextInt();
            }
            
            scanner.nextLine(); // Clear buffer
        }
    }
    
    /**
     * Calculate total marks, average and grade
     */
    private void calculateResults() {
        // Calculate total marks
        totalMarks = 0;
        for (int mark : marks) {
            totalMarks += mark;
        }
        
        // Calculate average percentage
        averagePercentage = (double) totalMarks / numberOfSubjects;
        
        // Assign grade based on percentage
        grade = assignGrade(averagePercentage);
    }
    
    /**
     * Assign grade based on average percentage
     */
    private String assignGrade(double percentage) {
        if (percentage >= 90) {
            return "A+ (Outstanding)";
        } else if (percentage >= 80) {
            return "A (Excellent)";
        } else if (percentage >= 70) {
            return "B+ (Very Good)";
        } else if (percentage >= 60) {
            return "B (Good)";
        } else if (percentage >= 50) {
            return "C (Average)";
        } else if (percentage >= 40) {
            return "D (Below Average)";
        } else {
            return "F (Fail)";
        }
    }
    
    /**
     * Get emoji based on grade
     */
    private String getGradeEmoji(double percentage) {
        if (percentage >= 90) return "🏆";
        else if (percentage >= 80) return "🌟";
        else if (percentage >= 70) return "👍";
        else if (percentage >= 60) return "✅";
        else if (percentage >= 50) return "📗";
        else if (percentage >= 40) return "📙";
        else return "📕";
    }
    
    /**
     * Display detailed results
     */
    private void displayResults() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("           📊 GRADE REPORT CARD 📊");
        System.out.println("=".repeat(50));
        
        // Display individual subject marks
        System.out.println("\n📚 SUBJECT-WISE MARKS:");
        System.out.println("-".repeat(40));
        System.out.printf("%-20s %s%n", "Subject", "Marks");
        System.out.println("-".repeat(40));
        
        for (int i = 0; i < numberOfSubjects; i++) {
            String status = marks[i] >= 40 ? "✅" : "❌";
            System.out.printf("%-20s %d/100 %s%n", subjectNames[i], marks[i], status);
        }
        
        System.out.println("-".repeat(40));
        
        // Display summary
        System.out.println("\n📈 SUMMARY:");
        System.out.println("-".repeat(40));
        System.out.println("📊 Total Marks: " + totalMarks + "/" + (numberOfSubjects * 100));
        System.out.printf("📉 Average Percentage: %.2f%%%n", averagePercentage);
        System.out.println("🎓 Grade: " + grade + " " + getGradeEmoji(averagePercentage));
        
        // Display remarks
        System.out.println("\n💬 REMARKS:");
        System.out.println("-".repeat(40));
        displayRemarks();
        
        System.out.println("=".repeat(50));
    }
    
    /**
     * Display remarks based on performance
     */
    private void displayRemarks() {
        if (averagePercentage >= 90) {
            System.out.println("🎉 Exceptional performance! Keep up the excellent work!");
        } else if (averagePercentage >= 80) {
            System.out.println("🌟 Great job! You're among the top performers!");
        } else if (averagePercentage >= 70) {
            System.out.println("👏 Very good performance! Keep pushing forward!");
        } else if (averagePercentage >= 60) {
            System.out.println("👍 Good effort! There's room for improvement.");
        } else if (averagePercentage >= 50) {
            System.out.println("📚 You passed! Work harder for better results.");
        } else if (averagePercentage >= 40) {
            System.out.println("⚠️ Just passed. Need significant improvement.");
        } else {
            System.out.println("📕 Failed. Please work harder and try again!");
        }
        
        // Check for any failed subjects
        int failedCount = 0;
        for (int mark : marks) {
            if (mark < 40) failedCount++;
        }
        
        if (failedCount > 0) {
            System.out.println("⚠️ You have " + failedCount + " subject(s) with marks below 40.");
        }
    }
    
    /**
     * Print welcome banner
     */
    private void printWelcomeBanner() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("     📚 STUDENT GRADE CALCULATOR 📚");
        System.out.println("          CODSOFT Java Internship");
        System.out.println("                  Task 2");
        System.out.println("=".repeat(50));
        System.out.println("\n📋 This calculator will:");
        System.out.println("   • Take marks for each subject (out of 100)");
        System.out.println("   • Calculate total marks and percentage");
        System.out.println("   • Assign grade based on performance");
        System.out.println("   • Display a detailed report card");
    }
    
    /**
     * Main method - Entry point
     */
    public static void main(String[] args) {
        GradeCalculator calculator = new GradeCalculator();
        calculator.run();
    }
}
