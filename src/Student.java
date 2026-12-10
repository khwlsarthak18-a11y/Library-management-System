public class Student extends User{
    public Student(int Userid,String name){
        super(Userid, name);
    }
    public int borrowLimit(){
        return 3;
    }
}