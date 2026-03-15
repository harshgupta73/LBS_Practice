package day2;

public class program2 {
	public static void main(String[] args) {
		int num=1000;
		int year=num/365;
		int weeks=(num%365)/7;
		int r_days=(num%365)%7;
		System.out.println(year+" "+weeks+" "+r_days);
	}
}
