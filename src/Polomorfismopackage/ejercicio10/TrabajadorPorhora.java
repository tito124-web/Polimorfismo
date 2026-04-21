package Polomorfismopackage.ejercicio10;

public class TrabajadorPorhora extends Trabajador {
	
	private double horastrabajadas;
	private double pagoporhora;
	
	
	public TrabajadorPorhora(double horastrabajadas, double pagoporhora) {
		super();
		this.horastrabajadas = horastrabajadas;
		this.pagoporhora = pagoporhora;
	}
	public double getHorastrabajadas() {
		return horastrabajadas;
	}
	public void setHorastrabajadas(double horastrabajadas) {
		this.horastrabajadas = horastrabajadas;
	}
	public double getPagoporhora() {
		return pagoporhora;
	}
	public void setPagoporhora(double pagoporhora) {
		this.pagoporhora = pagoporhora;
	}
	@Override
	public void calcularPago() {
		System.out.println("Horas trabajadas "  + ( horastrabajadas * pagoporhora) );
		
	}
	
	
	

}
