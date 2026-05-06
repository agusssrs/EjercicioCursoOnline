package Modules;

import java.time.LocalDate;

public class Inscripcion {
	private int idInscripcion;
	private Alumno alumno;
	private Curso curso;
	private LocalDate fechaInscripcion;
	private static int proximoIdInscripcion = 0;
	
	public Inscripcion(Alumno alumno, Curso curso) {
		this.idInscripcion = proximoIdInscripcion;
		proximoIdInscripcion++;
		
		this.alumno = alumno;
		this.curso = curso;
		this.fechaInscripcion = LocalDate.now();
	}

	@Override
	public String toString() {
		return "\nInscripcion [id=" + idInscripcion +
				   ", alumno=" + alumno.getNombre() +
				   ", curso=" + curso.getNombre() +
				   ", fecha=" + fechaInscripcion + "]";
	}
}
