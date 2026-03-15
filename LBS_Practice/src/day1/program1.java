package day1;

public class program1 {
	public static void main(String[] args) {
		int num=144;
		int num2=num/2;
		boolean flag=false;
		while(num2!=0) {
			int result=num2*num2;
			if(result==num) {
				flag=true;
				break;
			}
			num2--;
		}
		if(flag) {
			System.out.println("square");
		}
		else {
			System.out.println("not a square");
		}
	}
}
