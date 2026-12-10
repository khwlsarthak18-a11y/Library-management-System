public class Book {
    private int bookid;
    private String Book_name;
    private String Author;
    private int totalcopies;
    private int availablecopies;

    public Book(int bookid,String Book_name,String Author, int totalcopies){
        this.bookid=bookid;
        this.Book_name=Book_name;
        this.Author=Author;
        this.totalcopies=totalcopies;
        this.availablecopies=totalcopies;
    }

    public boolean isAvailable(){
        if(availablecopies>0){
            return true;
        }
        else{
            return false;
        }

    }
    public boolean issueCopy(){
        if(availablecopies>0){
        availablecopies=availablecopies-1; 
        return true;
        }
        return false;
    
    }
    public boolean returnCopy(){
        if(availablecopies<totalcopies){
        availablecopies=availablecopies+1;
        return true;
        }
        return false;
    }
    public int getbookid(){
        return bookid;

    }
    public String getBook_name(){
        return Book_name;

    }
    public String getAuthor(){
        return Author;
    }
    public int getTotal(){
        return totalcopies;
    }
    public int getavailablecopies(){
        return availablecopies;
    }
    public String toString(){
        return "BOOK{id= "+bookid +",title= " +Book_name +" ,Author= "+Author+ " ,available= "+ availablecopies +" ,totalCopies= "+totalcopies +"}"; 
    }
    public boolean equals(Object o){
        if(this==o){
            return true;
        }
        if(o==null|| getClass()!=o.getClass()){
            return false;
        }
        Book Other =(Book) o;
        return bookid== Other.bookid; //we write her bookid instead of bookid() bcz we accesing a field not calling a method;
    }
    public int hashCode(){
        return Integer.hashCode(bookid);
    }


}
