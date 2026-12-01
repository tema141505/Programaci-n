/*	Autor: Pablo Pastor Godoy
 * 	Fecha: 26/11/2026
 * 	Programa que muestra el valor más bajo de un vector,  la media de las posiciones pares y si hay 
 * 	más de 2 valores por debajo de la media
 */
package Pastor;


public class Pablo2 {
	//Función que lee los valores de un vector y me da el de menor valor
	public static int diaPosMenor (double [] temperaturas) {
		//Por defecto el dia más alto será el 30 y podría salir el dia 0
		//Con mi Constante me encargo de corregir ese problema
		final int CONVERSOR = 1;
		int diaPos = 0;
		double temperatura = temperaturas[0];
		for (int i = 0; i< temperaturas.length; i++) {
			if(temperatura>temperaturas[i]) {
				temperatura=temperaturas[i];
				diaPos = i;
			}
		}
		return diaPos+CONVERSOR;
	}
	//Función que devuelve la media de temperatura de los dias pares del vector
	public static double mediaRegistradaPares (double [] temperaturas) {
		//La primera constante cumple una función similar que en el anterior método
		//Me sirve para no tomar en cuenta un dia irreal como 0 y para tomar el valor 31
		//Como solo tomo en cuenta los valores pares necesito tomar (mas o menos) la mitad de los valores del vector
		//Al ser 31 devolvería 15 como mitad
		final int CONVERSOR1 = 1,CONVERSOR2 = 2;
		double mediaPar = 0,sumaMedia=0;
		
		for (int i = 0; i< temperaturas.length; i++) {
			if((i+CONVERSOR1)%2==0) {
				sumaMedia += temperaturas[i];
			}
		}
		mediaPar = sumaMedia/(temperaturas.length/CONVERSOR2);
		return mediaPar;
	}
	//Método que se encarga de comprobar si hay algún dia que sea el tercero con temperatura por debajp de la media
	//En caso de no haber más de 3 dias devuelve -1 
	public static int diaTresMasBajo (double [] temperaturas, double media) {
		final int CONVERSOR1 = 1;
		int pos = 0, i = 0,bajo = 0;
		while(i<temperaturas.length && bajo<3) {
			if(temperaturas[i]< media) {
				bajo++;
				pos = i;
			}
			i++;
		}
		//En caso de no haber registrado 3 dias devuelvo el dia -1 
		//Sino devuelvo la posición del array convertido en dia
		if(bajo<3) {
			pos = -1;
		}else {
			pos+=CONVERSOR1;
		}
		return pos;
	}
	
	
	public static void main(String[] args) {
		//Bloque de declaración de variables, constantes y clases 
		//dia hace referencia al dia exacto con la temperatura más baja
		//dia3 hace referencia al tercer dia con temperatura por debajo de la media 
		double [] temperaturas= {25.55, 0.68, 25.47, 14.35, 8.15, 8.74, 4.58, 16.12, 30.98, 16.13, 23.28, 16.99, 7.84, 27.53, -3.64, 29.53, 6.04, 11.08, 12.27, 19.28, 27.43, 21.63, 30.19, 26.8, 20.65, 2.88, 9.56, 4.59, 2.24, 4.2, 25.25};
		int dia = 0,dia3 = 0;
		double media;
		
		//Bloque de llamada a las funciones
		dia = diaPosMenor(temperaturas);
		System.out.printf("El dia con la temperatura más baja es %d\n",dia);
		media = mediaRegistradaPares(temperaturas);
		System.out.printf("La media de los dias pares es %.2fCº\n", media);
		dia3 = diaTresMasBajo(temperaturas, media);
		
		//Compruebo el valor de diaPos3 y si activa mi trigger de cumplido o incumplido
		if(dia3 == -1) {
			System.out.println("No hay más de tres dias que cumplan la condición");
		}else {
			System.out.printf("El dia numero %d es el tercero con temperatura debajo de la media.",dia3);
		}
	}
}
