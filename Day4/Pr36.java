public class Pr36 {
	public static void main(String[] args) {
		int num = Integer.parseInt(args[0]);
		int sum = 0;
		while(num > 0) {
			sum += num % 10;
			num /= 10;
		}
		while(sum > 9) {
			int temp = 0;
			while(sum > 0) {
				temp += sum % 10;
				sum /= 10;
			}
			sum = temp;
		}
		System.out.println("The sum of the digits of the given number is: "+sum);
	}
}
