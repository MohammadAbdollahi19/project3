import Ui.ConsoleMenu;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ConsoleMenu menu = new ConsoleMenu();
        boolean flag = true ;
        while (flag) {
            System.out.println("Project Management Menu ");
            System.out.println("1 : Create Member");
            System.out.println("2 : Edit Member");
            System.out.println("3 : Remove Member");
            System.out.println("4 : DisplayAllMembers");
            System.out.println("5 : Create Book");
            System.out.println("6 : Edit Book");
            System.out.println("7 : Remove Book");
            System.out.println("8 : dislplay AllBooks Or With GenreBooks Or Available Books");
            System.out.println("9 : Create Loan");
            System.out.println("10 : Edit Loan");
            System.out.println("11 : Remove Loan");
            System.out.println("12 : dislplay AllLoans Or WithMembersLoans Or WithGenreLoans");
            System.out.println("12 : Exit");
            System.out.print("Enter your choice: ");
            int choice = menu.readInteger();
            switch (choice) {
                case 1:
                    menu.createNewMember();
                    break;
                case 2:
                    menu.EditExistingMember();
                    break;
                case 3:
                    menu.removeMember();
                    break;
                case 4:
                    menu.displayAllMembers();
                    break;
                case 5:
                    menu.createNewBook();
                    break;
                case 6:
                    menu.EditExistingBook();
                    break;
                case 7:
                    menu.removeBook();
                    break;
                case 8:
                    menu.dislplayAllOraWithGenreOrAvailableBooks();
                    break;
                case 9:
                    menu.createNewLoan();
                    break;
                case 10:
                    menu.editExistingLoan();
                    break;
                case 11:
                    menu.removeLoan();
                    break;
                case 12:
                    menu.dislplayAllOrWithMembersOrWithGenreLoans();
                    break;
                case 13:
                    System.out.println("Goodbye");
                    flag = false;
                    break;
                default:
                    System.out.println("Invalid choice");
                    break;
            }
        }
        }
    }