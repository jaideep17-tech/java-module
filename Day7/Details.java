public class Details extends Person{
    private String mail;
    private int phno;

    public Details(String name,int age,String mail,int phno){
        super(name,age);
        this.mail=mail;
        this.phno=phno;
    }
    @Override
    void getData(){
        super.getData();
        System.out.println("mail is: "+mail);
        System.out.println("phno is: "+phno);
    }

}
    