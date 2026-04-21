package Polomorfismopackage.ejercicio2;

public class Rectangulo extends Figura{

	private int base;
	private int altura;
	
	
	
	
	
	public int getBase() {
		return base;
	}





	public void setBase(int base) {
		this.base = base;
	}





	public int getAltura() {
		return altura;
	}





	public void setAltura(int altura) {
		this.altura = altura;
	}





	public Rectangulo(int base, int altura) {
		super();
		this.base = base;
		this.altura = altura;
	}





	@Override
	public int calcular() {
		
		return base * altura;
	}





	@Override
	public String toString() {
		return "Rectangulo [base=" + base + ", altura=" + altura + ", calcular()=" + calcular() + "]";
	}

	/* 
	 * Hacemos nuestra clase hija que extends de Figura que es la clase padre 
	 * y creamos los atribitos area y altura y generamos getters and setters y reiscribimos el metodo de nuevo pero ahora para calcular el area de un rectangulo y genera,os 
	 * un to String para mostras los datos 
	 *  
	 *  */
	
	
	
}
