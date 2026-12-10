import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Transaction {
    private int transaction_id;
    private Book book;
    private User user;
    private LocalDate issueDate;
    private LocalDate dueDate;
    private LocalDate returnDate;   // stays null until the book is returned
    private int fine;

    public Transaction(int transaction_id,Book book,User user){
        this.transaction_id=transaction_id;
        this.book=book;
        this.user=user;
        this.issueDate=LocalDate.now();
        this.dueDate=issueDate.plusDays(14);
    }
    
    public boolean isOverdue() {
    if (returnDate == null) {
        return LocalDate.now().isAfter(dueDate);
    }
    return returnDate.isAfter(dueDate);
    }
    public int calculateFine(){
        if(!isOverdue()){
            return 0;
        }
        LocalDate actualreturndate;
        if(returnDate==null){
            actualreturndate=LocalDate.now();
        }
        else{
            actualreturndate=returnDate;
        }
        long latedays= ChronoUnit.DAYS.between(dueDate, actualreturndate);
        int finePerDay=2;
        return (int) latedays*finePerDay;
    }
    public boolean isReturned() {
    return returnDate != null;
}   
    public boolean markReturned() {
    if (returnDate == null) {
        returnDate = LocalDate.now();
        fine = calculateFine();
        return true;
    }
    return false;
}
public int gettransaction_id(){
    return transaction_id;
}
public Book getBook(){
    return book;
}
public User getUser(){
    return user;
}
public LocalDate getissueDate(){
    return issueDate;
}
public LocalDate getreturnDate(){
    return returnDate;
}
public LocalDate getdueDate(){
    return dueDate;
}
public int getFine(){
    return fine;
}
@Override 
public String toString(){
    return "Transaction_id= "+ transaction_id+ " ,Book= "+book+ " ,User= "+ user+" ,issueDate= "+issueDate+" ,dueDate= "+dueDate+ " ,returnDate= "+ returnDate +" ,Fine= "+ fine;
}

}
