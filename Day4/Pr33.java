public class Pr33 {

    public static void main(String[] args) {
        for(int i=1; i<=10; i++) {
            int result = 1;
            for(int j=2; j<=i; j++) {
                result *= j;
            }
            System.out.println(i+"! = "+result);
        }
    }
    
}
