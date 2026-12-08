import java.util.HashSet;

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
        
        
    }
}