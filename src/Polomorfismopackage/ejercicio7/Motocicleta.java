package Polomorfismopackage.ejercicio7;

public class Motocicleta extends Vehiculo{

	

	public Motocicleta(String modelo, String marca) {
		super(modelo, marca);
	}

	@Override
	public void encender() {
		System.out.println("la motocicleta esta ensendida " + toString());   //desde el metodo encender agregamos el to String par mostrar todos los datos 
	}

	@Override
	public String toString() {
		return "Motocicleta [modelo=" + modelo + ", marca=" + marca + "]";
	}

	/*extends desde la clase hija y creamos el constructor 
	 * Y modificamos el metodo encender 
	 * Y creamos un to String() para mostrar el nombre y la marca
	 * 
	 * 
	 * 
	 * */
	
	
	
	
}
