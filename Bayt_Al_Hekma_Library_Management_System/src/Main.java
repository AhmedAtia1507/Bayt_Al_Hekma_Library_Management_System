import LibraryItems.BookLibraryItem;
import LibraryItems.DVDLibraryItem;
import LibraryItems.LibraryItem;
import LibraryItems.MagazineLibraryItem;
import Members.Member;
import Members.StudentMember;
import Members.TeacherMember;

import java.util.Scanner;

public class Main {
    private static int getIntegerValueFromUser (
            Scanner inputScanner,
            String inputMessage
    ) {
        while ( true ) {
            try {
                System.out.print(inputMessage);
                String userInputString = inputScanner.nextLine().trim();
                return Integer.parseInt(userInputString);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number format entered!! Please enter an integer value");
            }
        }
    }

    private static double getDoubleValueFromUser (
            Scanner inputScanner,
            String inputMessage
    ) {
        while ( true ) {
            try {
                System.out.print(inputMessage);
                String userInputString = inputScanner.nextLine().trim();
                return Double.parseDouble(userInputString);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number format entered!! Please enter an valid double value");
            }
        }
    }

    private static String getNonBlankStringFromUser (
            Scanner inputScanner,
            String inputMessage
    ) {
        String userInput;
        while ( true ) {
            System.out.print(inputMessage);
            userInput = inputScanner.nextLine().trim();

            if ( userInput.isBlank() ) {
                System.out.println( "Invalid String Entered!!! Must not be blank. Please try again" );
            }
            else {
                return userInput;
            }
        }
    }

    private static int getPositiveIntegerValueFromUser (
            Scanner inputScanner,
            String inputMessage,
            boolean isZeroValid
    ) {
        int userInput;
        while ( true ) {
            userInput = getIntegerValueFromUser(inputScanner, inputMessage);

            if ( userInput > 0 || ( isZeroValid && userInput == 0 ) ) {
                return userInput;
            }
            else {
                System.out.println( "Invalid numeric value entered!!! Please try again." );
            }
        }
    }
    private static int getValidStudentGradeFromUser (
            Scanner inputScanner
    ) {
        int inputGrade;
        while ( true ) {
            inputGrade = getPositiveIntegerValueFromUser(inputScanner, "Please enter the student's grade: ", false);

            if ( StudentMember.checkValidGrade(inputGrade) ) {
                return inputGrade;
            }
            System.out.println( "Invalid Student Grade Entered!! Please try again" );
        }
    }
    private static double getPositiveDoubleValueFromUser (
            Scanner inputScanner,
            String inputMessage
    ) {
        double userInput;
        while ( true ) {
            userInput = getDoubleValueFromUser(inputScanner, inputMessage);

            if ( userInput <= 0 ) {
                System.out.println( "Invalid Number Entered!!! Must be a positive value. Please try again" );
            }
            else {
                return userInput;
            }
        }
    }
    public static int getUserTypeChoice (
            Scanner inputScanner,
            String type,
            String[] choices
    ) {
        int userChoice;

        while ( true ) {
            System.out.println( "Please enter the " + type + " type:" );
            for ( int index = 0; index < choices.length; index++ ) {
                System.out.println( ( index + 1 ) + ": " + choices[index] );
            }
            userChoice = getIntegerValueFromUser(inputScanner, "Please enter your choice: ");

            if ( userChoice < 1 || userChoice > choices.length ) {
                System.out.println( "Invalid Choice!! Please try again" );
            }
            else {
                return userChoice;
            }
        }
    }

    public static void addNewItem (
            Scanner inputScanner,
            Library library
    ) {
        int userItemTypeChoice = getUserTypeChoice(inputScanner, "library item", new String[]{ "Book", "Magazine", "DVD" });

        int newItemId = getPositiveIntegerValueFromUser(inputScanner, "Please enter the ID for the new library item: ", false);

        String newItemTitle = getNonBlankStringFromUser(inputScanner, "Please enter the title of the new item: ");

        LibraryItem newItem;
        switch (userItemTypeChoice) {
            case 1 -> {
                String newItemAuthor = getNonBlankStringFromUser(inputScanner, "Please enter the author for this book: ");
                newItem = new BookLibraryItem(newItemId, newItemTitle, newItemAuthor);
            }
            case 2 -> {
                int newItemIssueNumber = getPositiveIntegerValueFromUser( inputScanner, "Please enter the issue number of this magazine: ", false );
                newItem = new MagazineLibraryItem(newItemId, newItemTitle, newItemIssueNumber);
            }
            case 3 -> {
                double newItemDuration = getPositiveDoubleValueFromUser( inputScanner, "Please enter the duration of the DVD in minutes: ");
                newItem = new DVDLibraryItem(newItemId, newItemTitle, newItemDuration);
            }
            default -> {
                // This won't happen, but a double check won't hurt
                System.out.println( "Invalid Choice for Library Item type" );
                return;
            }
        }

        if ( library.addItem(newItem) ) {
            System.out.println( "Item added Successfully :) Here is its info:");
            System.out.println(newItem.getSummary());
        }
    }

    public static void registerNewMember (
            Scanner inputScanner,
            Library library
    ) {
        int userItemTypeChoice = getUserTypeChoice(inputScanner, "member", new String[]{ "Student", "Teacher" });

        int newMemberId = getPositiveIntegerValueFromUser(inputScanner, "Please enter the ID for the new member: ", false );

        String newMemberName = getNonBlankStringFromUser(inputScanner, "Please enter the name of the new member: ");

        Member newMember;
        switch (userItemTypeChoice) {
            case 1 -> {
                int newStudentGrade = getValidStudentGradeFromUser(inputScanner);
                newMember = new StudentMember(newMemberId, newMemberName, newStudentGrade);
            }
            case 2 -> {
                String newTeacherDepartment = getNonBlankStringFromUser( inputScanner, "Please enter the department of the new teacher: " );
                newMember = new TeacherMember(newMemberId, newMemberName, newTeacherDepartment);
            }
            default -> {
                // This won't happen, but a double check won't hurt
                System.out.println( "Invalid Choice for member type" );
                return;
            }
        }

        if ( library.registerMember(newMember) ) {
            System.out.println( "Member registered Successfully :) Here is his/her info:");
            System.out.println(newMember.getSummary());
        }
    }

    public static void borrowItem (
            Scanner inputScanner,
            Library library
    ) {
        int memberId = getPositiveIntegerValueFromUser(inputScanner, "Please enter the ID of member who wants to borrow: ", false);
        int itemId = getPositiveIntegerValueFromUser(inputScanner, "Please enter the ID of the item to be borrowed: ", false);

        if ( library.borrowItem(memberId, itemId) ) {
            System.out.println("Item Borrowed Successfully :)");
        }
    }

    public static void returnItem (
            Scanner inputScanner,
            Library library
    ) {
        int memberId = getPositiveIntegerValueFromUser(inputScanner, "Please enter the ID of member who wants to return the borrowed item: ", false);
        int itemId = getPositiveIntegerValueFromUser(inputScanner, "Please enter the ID of the item to be returned: ", false);
        int daysLate = getPositiveIntegerValueFromUser(inputScanner, "Please enter the number of days late from the return date: ", true);

        double lateFees = library.returnItem(memberId, itemId, daysLate);
        if ( !( lateFees >= -1.01 && lateFees <= -0.99 ) ) {
            System.out.println("Item Returned Successfully :)");
            System.out.printf("Late Fees: %.2f EGP", lateFees);
            System.out.println();
        }
    }

    public static void main ( String[] args ) {
        Scanner inputScanner = new Scanner(System.in);
        Library library = new Library();

        System.out.println( "Welcome to Bayt Al Hekma Library Management System!!");
        int userChoice;

        do {
            System.out.println( "====Library Management System Menu====" );
            System.out.println( "1. Add new item" );
            System.out.println( "2. Register new member" );
            System.out.println( "3. Display all items" );
            System.out.println( "4. Display all members" );
            System.out.println( "5. Borrow item" );
            System.out.println( "6. Return item" );
            System.out.println( "0. Exit" );
            System.out.println( "=====================================" );

            userChoice = getIntegerValueFromUser(inputScanner, "Please enter your choice: ");

            if ( userChoice == 0 ) {
                System.out.println( "Thank you for using our program!!!" );
                break;
            }

            switch ( userChoice ) {
                case 1 -> addNewItem(inputScanner, library);
                case 2 -> registerNewMember(inputScanner, library);
                case 3 -> library.displayItems();
                case 4 -> library.displayMembers();
                case 5 -> borrowItem(inputScanner, library);
                case 6 -> returnItem(inputScanner, library);
                default -> System.out.println("Invalid choice entered!! Please try again");
            }
        } while ( true );
        
        inputScanner.close();
    }
}