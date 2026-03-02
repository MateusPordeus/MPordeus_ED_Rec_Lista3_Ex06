package view;
import controller.ClasseControllerEx6;
import java.util.Scanner;
public class MainEx6 {

	public static void main(String[] args) {
		ClasseControllerEx6 cc6 = new ClasseControllerEx6();
		Scanner ler = new Scanner(System.in);
		
		System.out.print("Digite o Nº: ");
		int num = ler.nextInt();
		
		System.out.println("Somatória: "+cc6.FSomaSerie(num));
		
		ler.close();
	}

}
