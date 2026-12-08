import java.util.ArrayList;

abstract class User {
    private int Userid;
    private String name;
    private ArrayList<Book>borrowedBook = new ArrayList<>();
 
    public User(int Userid,String name){
        this.Userid=Userid;
        this.name=name;
    }
    public abstract int borrowLimit();
    public boolean canBorrow(){
        if(borrowedBook.size()<this.borrowLimit()){
            return true;
        }
        else{
            return false;
        }

    }
    public void addBorrowBook(Book book){
        if(canBorrow()){
        borrowedBook.add(book);
        }
    }
    public void removeBorrowBook(Book book){
        borrowedBook.remove(book);
    }
    public int getUserid(){
        return Userid;
    }
    public String getName(){
        return name;
    }
    public ArrayList<Book> getBorrowedBook(){
        return borrowedBook;
    }
    public String toString(){
        return "User_id= "+ Userid+" ,name "+ name+" ,BorrowedBook "+borrowedBook;
    }
    public boolean equals(Object o){
        if(this==o){
            return true;
        }
        if(o==null || getClass()!=o.getClass()){
            return false;
        }
        User order= (User) o;
        return Userid == order.Userid;
    }
    public int hashCode(){
        return Integer.hashCode(Userid);
    }

}
