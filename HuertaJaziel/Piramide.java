import java.util.Scanner;
	public class Piramide{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	int num,i;
	System.out.println("Ingrese un número para la altura de su pirámide");
	num=sc.nextInt();
	
	for(i=1;i<=num;i++){

		for(int j=i;j<num;j++){
			System.out.print(" ");
		}
		for(int a=1;a<=2*i-1;a++){
		System.out.print("*");
		}
	System.out.println();
		}
	}
}