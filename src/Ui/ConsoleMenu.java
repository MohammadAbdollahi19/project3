package Ui;

import Dto.BookDto;
import Dto.MemberDto;
import Model.Book;
import Model.Enum.BookStatus;
import Model.Enum.Genre;
import Model.Loan;
import Model.Member;
import Service.BookService;
import Service.LoanService;
import Service.MemberService;
import Exception.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ConsoleMenu {
    private BookService books;
    private MemberService members;
    private LoanService loans;
    int counterMember = 1;
    int counterBook = 1;
    int counterLoan = 1;
    Scanner sc = new Scanner(System.in);

    public void createNewMember() {
        try {
            System.out.println("Enter Member Name: ");
            String name = readString();
            System.out.println("Enter Member Email: ");
            String email = readString();
            System.out.println("Enter Member Phone: ");
            String phone = readString();
            members.add(new Member(counterMember, name, email, phone));
            counterMember++;
            System.out.println("Member Added Successfully");
        } catch (EntityAlreadyExistException e) {
            System.out.println(e.getMessage());
        }
    }

    public void removeMember() {
        try {
            Member member = selectMember();
            members.remove(member);
            System.out.println("Member Removed Successfully");
        } catch (MemberNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    public void EditExistingMember() {
        try {
            boolean flag = true;
            Member member;
            member = selectMember();
            while (flag) {
                System.out.println("Enter Your Number ");
                System.out.println("1 : Name");
                System.out.println("2 : Email");
                System.out.println("3 : Phone");
                int choise = readInteger();
                switch (choise) {
                    case 1:
                        System.out.println("Enter NewName: ");
                        String newname = readString();
                        members.updateName(member, newname);
                        System.out.println("Editing Member Successfully");
                        break;
                    case 2:
                        System.out.println("Enter NewEmail: ");
                        String newemail = readString();
                        members.updateEmailMember(member, newemail);
                        System.out.println("Editing Member Successfully");
                        break;
                    case 3:
                        System.out.println("Enter NewPhone: ");
                        String newphone = readString();
                        members.updatePhoneMember(member, newphone);
                        System.out.println("Editing Member Successfully");
                }
            }
        } catch (MemberNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
    public void displayAllMembers(){
        try{
        List<MemberDto> members2 = new ArrayList<>();
        List<Member> members3 = members.getAll();
        for (Member member : members3) {
            members2.add(new MemberDto(member.getName() , member.getEmail(), member.getPhone()));
        }
        for (MemberDto memberDto : members2) {
            System.out.println(memberDto);
        }
    }catch (EntityNotFoundException e) {
        System.out.println(e.getMessage());}
    }
    public void createNewBook() {
        try {
            System.out.println("Enter Book Title: ");
            String bookTitle = readString();
            System.out.println("Enter Book Author: ");
            String bookAuthor = readString();
            System.out.println("Enter Book Genre : ");
            Genre genre = selectGenre();
            System.out.println("Enter Status : ");
            BookStatus status = BookStatus.Available;
            books.add(new Book(bookTitle, counterBook, bookAuthor, genre, status));
            counterBook++;
            System.out.println("Book Added Successfully");
        } catch (EntityAlreadyExistException e) {
            System.out.println(e.getMessage());
        }
    }
    public void removeBook() {
        try {
            Book book = selectBook();
            if (book.isAvailable()) {
                books.remove(book);
                System.out.println("Book Removed Successfully");
            } else {
                System.out.println("Book in Loan");
            }
        } catch (BookNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
    public void EditExistingBook() {
        try {
            boolean flag = true;
            Book book = selectBook();
            while (flag) {
                System.out.println("Enter Your Number ");
                System.out.println("1 : Title");
                System.out.println("2 : Author");
                System.out.println("3 : Genre");
                int choise = readInteger();
                switch (choise) {
                    case 1:
                        System.out.println("Enter NewTitle: ");
                        String newTitle = readString();
                        books.updateName(book, newTitle);
                        System.out.println("Editing Book Successfully");
                        flag = false;
                        break;
                    case 2:
                        System.out.println("Enter NewAuthor: ");
                        String newAuthor = readString();
                        books.updateAuthor(book, newAuthor);
                        System.out.println("Editing Book Successfully");
                        flag = false;
                        break;
                    case 3:
                        System.out.println("Enter NewGenre: ");
                        Genre genre = selectGenre();
                        books.updateGenre(book, genre);
                        System.out.println("Editing Book Successfully");
                        flag = false;
                        break;
                    default:
                        System.out.println("Invalid Choice, Try Again");
                        flag = false;
                        break;
                }
            }
        } catch (BookNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
    public void dislplayAllOraWithGenreOrAvailableBooks() {
        try {
            boolean flag = true;
            while (flag) {
                System.out.println("Enter Your Number: ");
                System.out.println("1 : All Books");
                System.out.println("2 : With Genre");
                System.out.println("3 : Available Books");
                int choise = readInteger();
                List<BookDto> booksDto = new ArrayList<>();
                List<Book> books2 = books.getAll();
                switch (choise) {
                    case 1:
                    for (Book book : books2) {
                        booksDto.add(new BookDto(book.getTitle(), book.getAuthor(), book.getGenre(), book.getStatus()));
                    }
                    for (BookDto bookDto : booksDto) {
                        System.out.println(bookDto);
                    }
                    flag = false;
                    break;
                    case 2:
                       Genre genre = selectGenre();
                       for (Book book : books2) {
                           if (book.getGenre().equals(genre)) {
                               booksDto.add(new BookDto(book.getTitle(), book.getAuthor(), book.getGenre(), book.getStatus()));
                           }
                       }
                       for (BookDto bookDto : booksDto) {
                           System.out.println(bookDto);
                       }
                       flag = false;
                       break;
                    case 3 :
                        for (Book book : books2) {
                            if (book.getStatus() == BookStatus.Available) {
                                booksDto.add(new BookDto(book.getTitle(), book.getAuthor(), book.getGenre(), book.getStatus()));
                            }
                        }
                        for (BookDto bookDto : booksDto) {
                            System.out.println(bookDto);
                        }
                        flag = false;
                        break;
                       default:
                           System.out.println("Invalid Choice, Try Again");
                           break;
                }
            }
    } catch (EntityNotFoundException e) {
        System.out.println(e.getMessage());}
    }
    public void createNewLoan() {
        try {
            Member member = selectMember();
            Book book = selectBook();
            if (book.isAvailable() && member.isAvailable()) {
                book.markAsLoaned();
                member.markAsLoaned();
                LocalDate loanDate = LocalDate.now();
                LocalDate returnDeadLine = assignaDeadLineToLoan();
                loans.addLoan(new Loan(counterLoan, book, member, loanDate, returnDeadLine));
                counterLoan++;
            } else {
                throw new EntityNotAvailable("Entity Not Available");
            }
        } catch (MemberNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (BookNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (BookIsNotAvailable e) {
            System.out.println(e.getMessage());
        } catch (InvalidTimeException e) {
            System.out.println(e.getMessage());
        } catch (LoanAlreadyExistException e) {
            System.out.println(e.getMessage());
        }
    }
    public void removeLoan() {
        try {
            System.out.println("Enter Loan ID: ");
            int loanID = readInteger();
            Loan loan = loans.findByID(loanID);
            loan.returnBook();
            loan.getMember().minusCounter();
            if (loan.getMember().getCounter()<1) {
                loan.getMember().markAsAvailable();
            }
            loans.removeLoan(loan);
            System.out.println("Loan Removed Successfully");
        } catch (LoanNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
    public void editExistingLoan() {
        try {
            System.out.println("Enter Loan ID: ");
            int loanID = readInteger();
            Loan loan = loans.findByID(loanID);
            LocalDate returnDeadLine = assignaDeadLineToLoan();
            loan.setReturnDeadline(returnDeadLine);
            System.out.println("Editing Loan Successfully");
        } catch (LoanNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
    public void dislplayAllOrWithMembersOrWithGenreLoans() {
        try {
            boolean flag = true;
            List<Loan> loans1 = loans.getLoans();
            List<Loan> laons2 = new ArrayList<>();
            while (flag) {
                System.out.println("Enter Your Number: ");
                System.out.println("1 : All Loan");
                System.out.println("2 : With Member Loan");
                System.out.println("3 : With Genre Loan");
                int choise = readInteger();
                switch (choise) {
                    case 1:
                        for (Loan loan : loans1) {
                            System.out.println(loan);
                        }
                        flag = false;
                        break;
                    case 2:
                        Member member = selectMember();
                        for (Loan loan : loans1) {
                            if (loan.getMember().equals(member)) {
                                laons2.add(loan);
                            }
                        }
                        for (Loan loan : laons2) {
                            System.out.println(loan);
                        }
                        flag = false;
                        break;
                    case 3:
                        Genre genre = selectGenre();
                        for (Loan loan : loans1) {
                            if (loan.getBook().getGenre().equals(genre)) {
                                laons2.add(loan);
                            }
                        }
                        for (Loan loan : laons2) {
                            System.out.println(loan);
                        }
                        flag = false;
                        break;
                    default:
                        System.out.println("Invalid Choice, Try Again");
                        break;
                }
            }
        } catch (LoanNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (MemberNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
    public int readInteger() {
        while (true) {
            try {
                int input = sc.nextInt();
                sc.nextLine();
                return input;
            } catch (Exception e) {
                System.out.println("Invalid input , please try again");
                sc.nextLine();
            }
        }
    }

    public String readString() {
        while (true) {
            try {
                String input = sc.nextLine();
                if (!input.isEmpty()) {
                    return input;
                }
            } catch (Exception e) {
                System.out.println("Invalid input , please try again");
            }
        }
    }

    public Member selectMember() {
        Member member = null;
        boolean flag = true;
        while (flag) {
            System.out.println("Enter Your Number: ");
            System.out.println("1 : Name ");
            System.out.println("2 : Id ");
            int number = readInteger();
            switch (number) {
                case 1:
                    System.out.println("Enter Member Name: ");
                    String name = readString();
                    member = members.findByName(name);
                    flag = false;
                    break;
                case 2:
                    System.out.println("Enter Member Id: ");
                    int id = readInteger();
                    member = members.findByID(id);
                    flag = false;
                    break;
                default:
                    System.out.println("Invalid Input , Try Again");
            }
        }
        return member;
    }
    public Book selectBook() {
        Book book = null;
        boolean flag = true;
        while (flag) {
            System.out.println("Enter Your Number: ");
            System.out.println("1 : Name ");
            System.out.println("2 : Id ");
            int number = readInteger();
            switch (number) {
                case 1:
                    System.out.println("Enter Book Name: ");
                    String name = readString();
                    book = books.findByName(name);
                    flag = false;
                    break;
                case 2:
                    System.out.println("Enter Book Id: ");
                    int id = readInteger();
                    book = books.findByID(id);
                    flag = false;
                    break;
                default:
                    System.out.println("Invalid Input , Try Again");
            }
        }
        return book;
    }
    public Genre selectGenre() {
        Genre genre ;
        while (true) {
            System.out.println("Enter Genre: ");
            System.out.println("1 : Science");
            System.out.println("2 : Fiction");
            System.out.println("3 : History");
            System.out.println("4 : Technology");
            System.out.println("5 : Art");
            System.out.println("6 : Philosophy");
            System.out.println("7 : Biography");
            System.out.println("8 : Children");
            int choice =readInteger();
            switch (choice) {
                case 1:
                    genre = Genre.SCIENCE;
                    return genre;
                case 2:
                    genre = Genre.FICTION;
                    return genre;
                case 3:
                    genre = Genre.HISTORY;
                    return genre;
                case 4:
                    genre = Genre.TECHNOLOGY;
                    return genre;
                case 5:
                    genre = Genre.ART;
                    return genre;
                case 6:
                    genre = Genre.PHILOSOPHY;
                    return genre;
                case 7:
                    genre = Genre.BIOGRAPHY;
                    return genre;
                case 8:
                    genre = Genre.CHILDREN;
                    return genre;
                default:
                    System.out.println("Invalid Input , Try Again");
                   break;
            }
        }
    }
    public LocalDate assignaDeadLineToLoan() {
        try {
            LocalDate deadline = null;
            boolean flag = true;
            while (flag) {
                System.out.println("Enter Loan DeadLine:");
                System.out.print("Year: ");
                int year = readInteger();
                System.out.print("Month: ");
                int month = readInteger();
                System.out.print("Day: ");
                int day = readInteger();
                deadline = LocalDate.of(year, month, day);
                if (deadline.isBefore(LocalDate.now())) {
                    System.out.println("Deadline is impossible , try again");
                } else {
                    flag = false;
                }
            }
            return deadline;
        } catch (Exception e) {
            throw new InvalidTimeException("Invalid deadline , try again");
        }
    }
}
