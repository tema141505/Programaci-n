/*	Autor: Pablo Pastor Godoy
 * 	Fecha: 26/11/2026
 * 	Programa que calcula la cantida de horas que se emplean en el ofini, los salarios y el importe total
 */
package Pastor;

import java.util.Scanner;

public class Pablo1 {

	public static void main(String[] args) {
		//Bloque de declaración de variables, constantes y clases 
		//Los nombres de las contantes hacen referencia a sus intervalos
		Scanner teclado = new Scanner(System.in);
		final double HORA6 = 20.33f, HORA78 = 25.66f, HORA910 = 30f;
		final int MAXHORA = 10, MINHORA = 1;
		String nombreEmpleado;
		int horasTrabajadas, cantidadEmpleados = 0,cantidadHoras = 0;
		double importeTotal=0, salarioDiario=0;
		
		
		//Bloque introducción y validación de datos
		System.out.print("Introduzca su nombre: ");
		nombreEmpleado = teclado.nextLine();
		while(!nombreEmpleado.equalsIgnoreCase("FIN") && (cantidadEmpleados < 12)) {
			System.out.println("¿Cuantas horas ha trabajado este empleado?");
			horasTrabajadas = teclado.nextInt();
			while(horasTrabajadas>MAXHORA || horasTrabajadas<MINHORA) {
				System.out.println("Horas no permitidas, en esta empresa se trabaja este rango 1-10");
				System.out.println("¿Cuantas horas ha trabajado este empleado?");
				horasTrabajadas = teclado.nextInt();
			}
		//Almaceno la cantidad total de horas
			cantidadHoras += horasTrabajadas;
		//Recorro un bucle para sumar los salarios según el intervalo
			for(int i = 1; i<=horasTrabajadas; i++) {
				if(i<=6) {
					salarioDiario+=HORA6;
				}
				if(i>=7 && i<=8) {
					salarioDiario += HORA78;
				}
				if(i>=9) {
					salarioDiario += HORA910;
				}
			}
		//Sumo el salario diario al importe total de la empresa
		//Aumento la cantida de empleados
			importeTotal += salarioDiario;
			cantidadEmpleados++;
			teclado.nextLine();
			System.out.printf("El salario diario de %s es de %.2f€ correspondiente a %d horas de trabajo\n",nombreEmpleado,salarioDiario,horasTrabajadas);
			System.out.println("Introduzca su nombre: ");
			salarioDiario = 0;
			nombreEmpleado = teclado.nextLine();
		}
		System.out.printf("Se han procesado %d horas con un importe total de %.2f€",cantidadHoras,importeTotal);
		teclado.close();
	}

}
