package Polomorfismopackage.ejercicio4;

public class Cuenta {
	
	protected double saldo;     

	public Cuenta(double saldo) {
		super();
		this.saldo = saldo;
	}
	
	
	public double depositar(double monto) {
		this.saldo += monto;
		return this.saldo = monto;
		
		
	}

	/*Creamos una clase Cuenta que va a hacer nuestra clase padre y creamos el atributo saldo 
	 *  
	 *  Y creamos un metodo depositar que le se lo vamos a heredar a la clase hija
	 * 
	 * 
	 * 
	 * */
}
