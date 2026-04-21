package Polomorfismopackage.ejercicio8;

public class ProductoDigital extends Producto{

	private String fecha;
	private String tamaño;
	public ProductoDigital(String nombre, String precio, String fecha, String tamaño) {
		super(nombre, precio);
		this.fecha = fecha;
		this.tamaño = tamaño;
	}
	
	
	
	
	public String getFecha() {
		return fecha;
	}




	public void setFecha(String fecha) {
		this.fecha = fecha;
	}




	public String getTamaño() {
		return tamaño;
	}




	public void setTamaño(String tamaño) {
		this.tamaño = tamaño;
	}




	@Override
	public void mostrarDiscripcion() {
		System.out.println("El nombre del producto es " + nombre + " y el precio es " + precio + " la fecha de emicion es " + fecha + " tamallo de descarga " + tamaño);
	}
//	extends de la clase padre y se agredo mas atributos como fecha y tamaño 
//	y la sobreescritura del metodo y creacion de getters and setters
	
}
