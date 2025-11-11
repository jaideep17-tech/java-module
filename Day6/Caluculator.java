public class Caluculator {
    int num1;
    int num2;

    public Caluculator(int i, int j) {
        this.num1=i;
        this.num2=j;
    }

    //Addition
    int add(int num1,int num2){
        return num1+num2;
    }

    //Subtraction
    int sub(int num1,int num2){
        return num1-num2;
    }

    //Multiplication
    int mul(int num1,int num2){
        return num1*num2;

    }

    //Division
    int div(int num1,int num2){
        if(num2!=0){
            return num1/num2;

        }
        else{
            System.out.println("Error: Division by zero");
            return 0;
        }
    }
     
    //Modulus
    int mod(int num1,int num2)
    {
        if(num2!=0){
            return num1%num2;
        }
        else{
            System.out.println("Error: Division by zero");
            return 0;
        }
    }  
    
        void display(){
            System.out.println("1st Number: "+num1);
            System.out.println("2nd Number: "+num2);
            System.out.println("Addition: "+add(num1,num2));
            System.out.println("Subtraction: "+sub(num1,num2)); 
            System.out.println("Multiplication: "+mul(num1,num2));
            System.out.println("Division: "+div(num1,num2));
            System.out.println("Modulus: "+mod(num1,num2));
        }

    
}
