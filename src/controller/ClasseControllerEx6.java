package controller;

public class ClasseControllerEx6 {

	public ClasseControllerEx6() {
		super();
	}

	public double FSomaSerie(double n) {
		if(n == 0){
			return 0;
			//A chamada da função termina quando o valor de "n" chega a 0;
		}
		else {
			//System.out.println(1+", "+n);
			return (1/+Fat(n))+FSomaSerie(n-1);
			//A cada chamada da função é realizada a fração e chamada da função fatorial para o tremo "n",
			//diminuindo-o por 1 até atingir 0;
		}
	}
	
	public double Fat(double num) {
		if(num == 1) {
			return 1;
		}
		
		else {
			return num*Fat(num-1);
		}
	}
}
