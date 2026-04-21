package Polomorfismopackage.ejercicio6;

public class Estudiante extends Persona {

	private String name;
	private String carnet;
	private String carrera;
	public Estudiante(String carnet, String carrera, String name) {
		super();
		this.carnet = carnet;
		this.carrera = carrera;
		this.name = name;
	}
	public String getCarnet() {
		return carnet;                                             // creamos getters and setters par los atributos de la clase hija que es estudiante 
		                                                              //y creamos el constructor 
	}
	public void setCarnet(String carnet) {
		this.carnet = carnet;
	}
	public String getCarrera() {
		return carrera;
	}
	public void setCarrera(String carrera) {
		this.carrera = carrera;
		
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	@Override
	public void presentarse() {
		System.out.println("hola mi nombre es " + name + " y mi carnet es " + carnet + " y estoy estudiando la carrea" + carrera  );
		
	}
	
	/*Creamos la clase hija donde extends de la clase padre y sobreescribimos el  metodo
	 * 
	 * 
	 * 
	 * */
	
	
}
