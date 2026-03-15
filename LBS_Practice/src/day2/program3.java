package day2;

public class program3 {
	public static void main(String[] args) {
		int start = 1;
        int end = 10;
        int sum = 0;

        for(int i = start; i <= end; i++) {
            if(i % 2 == 0) {
                sum = sum + i;
            }
        }

        System.out.println("Sum of even numbers = " + sum);
	}
}
