import java.util.ArrayList;
import java.util.HashMap;

public class Library {
    private String name;
    private HashMap<Integer,Book>books=new HashMap<>();
    private HashMap<Integer,User> users=new HashMap<>();
    private HashMap<Integer,Transaction>transactions=new HashMap<>();
    private int nextTransactionId = 1;
    
    public Library(String name){
       this.name=name;
    }
    
    public boolean addBook(Book book){
        int id=book.getbookid();
        if(books.containsKey(id)){
           return false;
        }
        books.put(id,book);
        return true;
    }
    public boolean registerUser(User user){
        int id=user.getUserid();
        if(users.containsKey(id)){
            return false;
        }
        users.put(id,user);
        return true;
    }
    public void displayallBooks(){
         for(Book x:books.values()){
            System.out.println(x);
         }
    }
    public boolean issueBook(int userId,int bookid){
        User user=users.get(userId);
        Book book=books.get(bookid);
        if (user == null || book == null) {
        return false;
    }
        if (!user.canBorrow()) {
        return false;
    }
        if (!book.issueCopy()) {
        return false;
    }
        Transaction t = new Transaction(nextTransactionId, book, user);
        transactions.put(nextTransactionId, t);
        nextTransactionId++;
        user.addBorrowBook(book);
        return true;
}
    public boolean returnBook(int transactionId){
        Transaction transaction =transactions.get(transactionId);
        if(transaction==null){
            return false;
           
        }
        if (!transaction.markReturned()) {
           return false;
        }
        Book book = transaction.getBook();
        book.returnCopy();
        User user = transaction.getUser();
        user.removeBorrowBook(book);
        return true;
    }
    public ArrayList<Book> searchByTitle(String text) {
    ArrayList<Book> result = new ArrayList<>();
    for (Book b : books.values()) {
          if (b.getBook_name().toLowerCase().contains(text.toLowerCase())){
            result.add(b);
          }
        }
    return result;
   }
    public String getName(){
        return name;
    }

    

    
}
