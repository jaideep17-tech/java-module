public class Bankaccount1 {
    int accno;
    String accname;
    double accbalance;
    static double intrestrate;

    //Static block to initialize
    static{
        intrestrate=4.5;
    }

        //Constructor
    public Bankaccount1(int accno, String accname, double accbalance) {
      
           this.accno=accno;
           this.accname=accname;
           this.accbalance=accbalance;               
    }
    
       //Static method to calculate interest
       public static double caluclateIntrestrate(double accbalance){
        return (intrestrate/100)*accbalance;
       } 
       //Deposit method
       public void deposit(double amount){
        if(amount>0){
            accbalance+=amount;
            System.out.println("Deposited"+amount);
        }
        else{
            System.out.println("Invalid amount");
        }
       }

       // withdraw method
       public void withdraw(double ammount){
        if(ammount>0 && ammount<=accbalance){
            accbalance-=ammount;
            System.out.println("Withdrawn"+ammount);
        }
        else{
            System.out.println("Invalid amount or insufficient balance");
        }
       }
 
         void display(){

            System.out.println("accname"+accname);
            System.out.println("accno"+accno);
            System.out.println("accbalance"+accbalance);
            System.out.println("intrestrate"+intrestrate+"%");
            System.out.println("Intrest Earned"+caluclateIntrestrate(accbalance));
         }
}  
        