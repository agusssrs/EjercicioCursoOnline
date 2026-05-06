package Modules;

import java.time.LocalDate;

public class Curso {
	private int idCurso;
	private String nombre;
	private LocalDate fechaInicio;
	private int cupoMaximo;
	private static int proximoIdCurso = 0;
	
	public Curso(String nombre, LocalDate fechaInicio, int cupoMaximo) throws Exception{
		if(fechaInicio.isBefore(LocalDate.now())) {
			throw new Exception("La fecha de inicio no puede ser anterior a la fecha de hoy.");
		}
		
		if(cupoMaximo <= 0) {
			throw new Exception("Cupo invalido");
		}
		
		this.idCurso = proximoIdCurso;
		proximoIdCurso++;
		this.nombre = nombre;
		this.fechaInicio = fechaInicio;
		this.cupoMaximo = cupoMaximo;
	}

	public int getIdCurso() {
		return idCurso;
	}

	public String getNombre() {
		return nombre;
	}

	@Override
	public String toString() {
		return "\nCurso [idCurso=" + idCurso +
				   ", nombre=" + nombre +
				   ", fechaInicio=" + fechaInicio +
				   ", cupoMaximo=" + cupoMaximo + "]";
	}
}
