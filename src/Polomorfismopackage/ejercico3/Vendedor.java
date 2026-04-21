package Polomorfismopackage.ejercico3;

public class Vendedor extends Empleado {

	private int comicion;

	public Vendedor(String nombre, int pago, int comicion) {
		super(nombre, pago);
		this.comicion = comicion;
	}

	public int getComicion() {
		return comicion;
	}

	public void setComicion(int comicion) {
		this.comicion = comicion;
	}

	@Override
	public void resumen(int pago) {
		
		
		
		System.out.println("Nombre del empleado es "  + nombre + " y rl total de pago es de " + (pago + comicion));
	}
	
	 /* Hcemos nuestra clase hija y la extends de la clase padre que es Empleado y sobre escribimos el metodo para mostrar 
	  * el nuevo resumen 
	  * 
	  * En la clase hija que es vendedor hacemos un atributo que es comicion  y en el metodo hacemos la opreracion
	  * para mostrar el total.
	  * 
	  * Y agregamos getter and seters.
	  * 
	  * 
	  * */
	
	
}
