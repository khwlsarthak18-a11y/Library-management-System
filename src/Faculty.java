public class Faculty extends User{
    public Faculty(int User_id,String name){
        super(User_id,name);
    }
    public int borrowLimit(){
        return 5;
    }
}

