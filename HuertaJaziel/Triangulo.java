import java.util.Scanner;
	public class Triangulo{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	int num1, n, j, num=1;
	System.out.println("Ingresa un número para la altura");
	n=sc.nextInt();
	for(num1=0;num1<=n;num1++){
		for(j=1;j<=num1;j++){	
			System.out.print(num + " ");
			num++;
		}
		System.out.println();
		}
	}
}