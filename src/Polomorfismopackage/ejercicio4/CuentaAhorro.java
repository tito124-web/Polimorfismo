package Polomorfismopackage.ejercicio4;

public class CuentaAhorro extends Cuenta{

	public CuentaAhorro(double saldo) {
		super(saldo);
	}

	@Override
	public double depositar(double monto) {
		double interes = 0.05;
        double interesGanado = monto * interes;  // 5% del monto
        this.saldo += monto + interesGanado;     // actualiza el saldo
        return this.saldo;
	}

	@Override
	public String toString() {
		return "CuentaAhorro [saldo=" + saldo + "]";
	}

	
	/*
	 * Creamos la clase hija que es Cuenta Ahorro y sobreescribimos el medoto 
	 * adentro del metodo creamos una variable llamada interes donde la multiplicaremos con el saldo ingresado y 
	 * creamos un to String para mostrar el resultado. 
	 * 
	 * */
	
	
}
