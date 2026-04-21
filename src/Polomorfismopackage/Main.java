package Polomorfismopackage;

import java.util.Scanner;

import Polomorfismopackage.ejercicio1.Animal;
import Polomorfismopackage.ejercicio1.Perro;
import Polomorfismopackage.ejercicio10.Trabajador;
import Polomorfismopackage.ejercicio10.TrabajadorPorhora;
import Polomorfismopackage.ejercicio2.Figura;
import Polomorfismopackage.ejercicio2.Rectangulo;
import Polomorfismopackage.ejercicio4.Cuenta;
import Polomorfismopackage.ejercicio4.CuentaAhorro;
import Polomorfismopackage.ejercicio5.Avion;
import Polomorfismopackage.ejercicio5.Trasporte;
import Polomorfismopackage.ejercicio6.Estudiante;
import Polomorfismopackage.ejercicio6.Persona;
import Polomorfismopackage.ejercicio7.Motocicleta;
import Polomorfismopackage.ejercicio7.Vehiculo;
import Polomorfismopackage.ejercicio8.Producto;
import Polomorfismopackage.ejercicio8.ProductoDigital;
import Polomorfismopackage.ejercicio9.Guitarra;
import Polomorfismopackage.ejercicio9.Instrumento;
import Polomorfismopackage.ejercico3.Empleado;
import Polomorfismopackage.ejercico3.Vendedor;

public class Main {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int opcion;
		
		do {
			
			System.out.println("\n========== MENU ==========");
            System.out.println("1.  Docente y Estudiante");
            System.out.println("2.  Cuentas Bancarias");
            System.out.println("3.  Fecha de Vencimiento");
            System.out.println("4.  Bus");
            System.out.println("5.  Gerente");
            System.out.println("6.  Perro");
            System.out.println("7.  Moto");
            System.out.println("8.  Figuras Geometricas");
            System.out.println("9.  Libro Digital");
            System.out.println("10. Factura");
            System.out.println("0.  Salir");
            System.out.println("==========================");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();
			switch (opcion) {
            case 1:
                ejercicio1();
                break;
            case 2:
                ejercicio2();
                break;
            case 3:
                ejercicio3();
                break;
            case 4:
            	 ejercicio4();
                break;
            case 5:
            	ejercicio5();
                break;
            case 6:
            	ejercicio6();
                break;
            case 7:
            
               ejercicio7();
                break;
            case 8:
            	ejercicio8();
                break;
            case 9:
            	 ejercicio9();
                break;
            case 10:
            	ejercicio10();
                break;
            case 0:
                System.out.println("Saliendo del programa...");
                break;
            default:
                System.out.println("Opcion invalida. Intente de nuevo.");
        }
			
			
		}
	while (opcion != 0);
		
		  sc.close();

	}
	
	
	
	public static void ejercicio1() {
		
		Animal ani = new Perro ("Kyra");
		
			
		System.out.println(ani.toString());
	}
	
	
	public static void ejercicio2() {
		Figura fig = new Rectangulo(5,7);
		System.out.println(fig.toString());
		
		
	}
	
	
	public static void ejercicio3() {
		Empleado em = new Vendedor("tito", 200, 30);
		
		em.resumen(200);
		
		
		
	}
	
public static void ejercicio4() {
	
	Cuenta cu = new CuentaAhorro(200.00);
	
	System.out.println(cu.toString());
	cu.depositar(30.00);
	 System.out.println(cu.toString());
	
}
	
public static void ejercicio5() {
	Trasporte tra = new Avion();
	
	tra.moverse();
	
	
	
}

public static void ejercicio6() {
	Persona per = new Estudiante("0905-25-21930", "Ingenieria en sistemas", "TITO");
	
	per.presentarse();
	
}
	
public static void ejercicio7() {
	
	Vehiculo ve = new Motocicleta(null,null);
		
	ve.encender();
	
}

public static void ejercicio8() {
	
	Producto pro = new ProductoDigital("silet hill", "800", "13/05/2007", "5.0Gb");
	pro.mostrarDiscripcion();	
}


public static void ejercicio9() {
	
	Instrumento gu = new Guitarra();
	
	gu.tocar();
	
	
	
	
}


public static void ejercicio10() {
	
	Trabajador tra = new TrabajadorPorhora(40.0, 15.0);
	tra.calcularPago();
	
	
}
	
}
