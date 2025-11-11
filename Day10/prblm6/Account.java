package prblm6;

public class Account {
    String acctype;
    int accno;
    double minbalance;
    
  public Account(String acctype, int accno, double minbalance) {
        this.acctype = acctype;
        this.accno = accno;
        this.minbalance = minbalance;
        
    }

    public void calculateIntrest(){
        double intrest=minbalance*0.05;
        System.out.println("Intrest: "+intrest);

    }

    public void display() {
        System.out.println("Account Type: " + acctype);
        System.out.println("Account Number: " + accno);
        System.out.println("Balance: " + minbalance);
    }
    
}
  