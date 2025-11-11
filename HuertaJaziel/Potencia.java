import java.util.Scanner;
	public class Potencia{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	int i, base,poten, resul=1;
	System.out.println("Ingresa el primer número para la base");
	base=sc.nextInt();
	System.out.println("Ingresa el segundo número para el exponente");
	poten=sc.nextInt();
	
	for(i=1; i<=poten ;i++){
		resul=resul*base;
	}
	System.out.println("La potencia del número es:" + resul);
	}
}