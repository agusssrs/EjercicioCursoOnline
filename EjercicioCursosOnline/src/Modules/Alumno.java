package Modules;

public class Alumno {
	private int legajo;
	private String nombre;
	private int edad;
	private static int proximoLegajo = 0;
	
	public Alumno(String nombre, int edad) throws Exception{
		this.legajo = proximoLegajo;
		proximoLegajo++;
		this.nombre = nombre;
		if(edad<0) {
			throw new Exception("Edad invalida");
		} else {
			this.edad = edad;
		}
	}

	public int getLegajo() {
		return legajo;
	}

	public void setLegajo(int legajo) {
		this.legajo = legajo;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) throws Exception {
		if(edad < 0) {
			throw new Exception("Edad invalida");
		}
		this.edad = edad;
	}

	public static int getProximoLegajo() {
		return proximoLegajo;
	}

	public static void setProximoLegajo(int proximoLegajo) {
		Alumno.proximoLegajo = proximoLegajo;
	}
	
	@Override
	public String toString() {
		return "Alumno: " + legajo + " | " + nombre + " | Edad: " + edad;
	}
}
