import java.util.HashSet;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Main {
    public static void main(String[] args) {
        Book b = new Book(1, "Java Basics", "Someone", 3);

        System.out.println("Available: " + b.getavailablecopies());   // expect 3

        b.issueCopy();
        System.out.println("After issue: " + b.getavailablecopies()); // expect 2

        b.returnCopy();
        b.returnCopy();   // one extra return
        System.out.println("After 2 returns: " + b.getavailablecopies()); // should be 3, not 4

        Book b1= new Book(1,"javabaisc","me",2);
        System.out.println(b.equals(b1));
        HashSet<Book>s =new HashSet<>();
        s.add(b);
        s.add(b1);
        System.out.println(s.size());//1

        Book single = new Book(2, "One Copy", "Me", 1);
        System.out.println(single.issueCopy());  // true
        System.out.println(single.issueCopy());  // false, nothing left
        System.out.println(single.isAvailable()); // false
        System.out.println(b1);

        Student s1= new Student(12,"sarthak");
        Faculty f1= new Faculty(11, "shsihsier");
        System.out.println(s1.borrowLimit());
        System.out.println(f1.borrowLimit());
        for(int i=1;i<5;i++){
            s1.addBorrowBook(new Book(20+i,"book"+i,"Jk",3));
        }
        System.out.println(s1+" ");
        System.out.println(s1.getBorrowedBook().size());  // 3, the 4th add was blocked
        System.out.println(s1.canBorrow());               // false

        System.out.println(s1.equals(new Student(12, "Someone Else")));  // true, same userId
        LocalDate today=LocalDate.now();
        System.out.println(today);
        LocalDate due = today.plusDays(14);
        System.out.println(due);
        System.out.println(LocalDate.now().isAfter(due));//false
        Book book = new Book(1, "Java Basics", "Someone", 3);
        Student s3 = new Student(1, "Rahul");

        Transaction t= new Transaction(123, book,s3);
        System.out.println(t.isOverdue());        // true
        System.out.println(t.calculateFine());    // 10
        System.out.println(t.markReturned());     // true
        System.out.println(t.markReturned());     // false
        System.out.println(t.calculateFine());          // 10

       
        
        Library lib = new Library("City Library");
        System.out.println(lib.addBook(new Book(1, "Java", "X", 2)));   // true
        System.out.println(lib.addBook(new Book(1, "Other", "Y", 1)));  // false, id 1 exists
        System.out.println(lib.addBook(new Book(2, "C++", "Y", 1)));    // true
        System.out.println(lib.registerUser(new Student(1, "Rahul")));  // true
        System.out.println(lib.registerUser(new Faculty(1, "Dr. Rao"))); // false, same user id
        lib.displayallBooks();                         // prints Java and C++ only
        Library lib1 = new Library("City Library");
        lib1.addBook(new Book(1, "Java", "X", 1));
        System .out.println(lib1.issueBook(9, 1));   // false, user 9 doesn't exist
        lib1.displayallBooks();                      // available should still be 1
        Library lib3=new Library("knowlege centre");
        lib3.addBook(new Book(1011,"java","jks",23));
        lib3.registerUser(new Student(1, "Rahul"));
        System.out.println(lib.issueBook(1, 1));    // true
        System.out.println(lib.returnBook(1));      // true
        System.out.println(lib.returnBook(1));      // false, already returned
        System.out.println(lib.returnBook(99));     // false, no such transaction
        lib3.displayallBooks();                       // available 1, not 2
        lib3.addBook(new Book(1, "Java Basics", "X", 2));
        lib3.addBook(new Book(2, "Advanced Java", "Y", 1));
        lib3.addBook(new Book(3, "C++ Guide", "Z", 1));
        System.out.println(lib3.searchByTitle("java"));    // books 1 and 2
        System.out.println(lib3.searchByTitle("JAVA"));    // books 1 and 2 again
        System.out.println(lib3.searchByTitle("python"));  // [] (empty list)

        
        
    }
}