package Polomorfismopackage.ejercicio8;

public class Producto {
	protected String nombre;
	protected String precio;
	
	
	public Producto(String nombre, String precio) {
		super();
		this.nombre = nombre;
		this.precio = precio;
	}


	public void mostrarDiscripcion() {
		
		System.out.println("El nombre del producto es " + nombre + " y el precio es " + precio);
		
		
	}
	
	
	/*Cr4aacion de clase padre llamado producto 
	 * 
	 * creacion de atributos llamados nombre y precio
	 * 
	 * cracion de cpntructor 
	 * y creacion de metodo mostrDescripcion
	 * 
	 * 
	 * 
	 * */
}
