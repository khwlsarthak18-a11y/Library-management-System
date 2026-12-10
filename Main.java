import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Main {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        Library lib =new Library("knowledge centre");
        int choice =-1;
        while(choice!=0){
            System.out.println("\n1. Add book");
            System.out.println("2. Register user");
            System.out.println("3. Issue book");
            System.out.println("4. Return book");
            System.out.println("5. Search book");
            System.out.println("6. Show all books");
            System.out.println("7. Show overdue");
            System.out.println("0. Exit");
            System.out.print("Choice: ");
            choice = sc.nextInt();
            sc.nextLine();          
            switch(choice){
                case 6:
                    lib.displayallBooks();
                    break;
                case 0:
                    System.out.println("Bye");
                    break;
                case 1:{
                    System.out.println("Book id: ");
                    int bookid=sc.nextInt();
                    sc.nextLine();
                    System.out.println("Title: ");
                    String title= sc.nextLine();
                    System.out.println("Author: ");
                    String Author =sc.nextLine();
                    System.out.println("Totalcopies: ");
                    int totalCopies =sc.nextInt();
                    Book b= new Book(bookid,title,Author,totalCopies);
                    if(lib.addBook(b)){
                       System.out.println("Book is added");
                    } 
                    else{
                        System.out.println("Already exist");
                    }
                    break;
                }
                case 2:{
                    System.out.println("UserId: ");
                    int userId=sc.nextInt();
                    sc.nextLine();
                    System.out.println("Name: ");
                    String name=sc.nextLine();

                    User u;
                    System.out.print("Type (1 = Student, 2 = Faculty): ");
                    int type=sc.nextInt();
                    if(type==1){
                        u=new Student(userId, name);
                    }
                    else{
                        u=new Faculty(userId, name);
                    }
                    if(lib.registerUser(u)){
                        System.out.println("User added");
                    }
                    else{
                        System.out.println("User exist");
                    }

                    break;
                }
                case 3: {
                  System.out.print("User id: ");
                  int userId = sc.nextInt();
                  System.out.print("Book id: ");
                  int bookId = sc.nextInt();
                  sc.nextLine();

                  int tid = lib.issueBook(userId, bookId);
                  if (tid != -1) {
                  System.out.println("Issued. Transaction id: " + tid);
                  } else {
                  System.out.println("Not issued");
                  }
                  break;
}
                case 4:{
                    System.out.println("Transaction id: ");
                    int transaction_id = sc.nextInt();
                    sc.nextLine();
                    if(lib.returnBook(transaction_id)){
                        System.out.println("Returned");
                    }
                    else{
                        System.out.println("not returned");
                    }
                    break;
                }
                case 5:{
                    System.out.println("Book name: ");
                    String name=sc.nextLine();
                    ArrayList<Book>found=lib.searchByTitle(name);
                    if(found.isEmpty()){
                        System.out.println("Not found");
                    }
                    else{
                        for(Book b:found){
                            System.out.println(b);
                        }
                    }
                    break;
                }
                case 7:
                  lib.showOverdue();
                  break;

                default:
                    System.out.println("Invalid");
    
            }

        }
        
    
    }
}