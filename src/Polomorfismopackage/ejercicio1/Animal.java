package Polomorfismopackage.ejercicio1;

public abstract  class Animal {
	protected String name;           // Creamos una clase pardre con un atributo

	public Animal(String name) {     // creamos un contructor
		
		super();
		this.name = name;    
	}

	public String getName() {              // Creamos getters and setters 
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	
	

	public abstract String hacersonido(); 
		
}


   /* Aplicamos la herencia de la sigunete manera  la clase Animal va a hacer nuestra clase padre y la clasr hija va a heredar el metodo para poder
rediscribirlo  y aplicamos adstract en la clase padre, esto nos ayuda a que en el metodo que declare en la clase padre para solo lo cree pero no escribo nada  esto nos sirve
para que en cada clase hija lo pueda modificar a su manera  y evitamos escribir mas codigo */