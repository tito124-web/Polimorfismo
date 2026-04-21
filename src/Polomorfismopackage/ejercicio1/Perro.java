package Polomorfismopackage.ejercicio1;

public  class Perro extends Animal {

	public Perro(String name) {
		super(name);
	}

	@Override
	public String hacersonido() {
		return "El pero ladra";
	}

	@Override
	public String toString() {
		return "Perro [name=" + name + ", hacersonido()=" + hacersonido() + "]";
	}
	
	

}
