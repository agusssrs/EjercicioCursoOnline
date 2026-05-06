package Modules;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Academia {
	private String nombre;
	private List<Alumno> alumnos;
	private List<Curso> cursos;
	private List<Inscripcion> inscripciones;
	
	public Academia(String nombre) {
		this.nombre = nombre;
		alumnos = new ArrayList<Alumno>();
		cursos = new ArrayList<Curso>();
		inscripciones = new ArrayList<Inscripcion>();
	}
	
	public boolean agregarAlumno(String nombre, int edad) throws Exception{
		Alumno nuevo = new Alumno(nombre, edad);
		return alumnos.add(nuevo);
	}
	
	public boolean agregarCurso(String nombre, LocalDate fechaInicio, int cupoMaximo) throws Exception{
		Curso nuevo = new Curso(nombre, fechaInicio, cupoMaximo);
		return cursos.add(nuevo);
	}
	
	public Alumno traerAlumno(int legajo) {
		Alumno aux = null;
		int i = 0;
		
		while(i<alumnos.size() && aux == null) {
			if(alumnos.get(i).getLegajo() == legajo) {
				aux = alumnos.get(i);
			}
			i++;
		}
		return aux;
	}
	
	public Curso traerCurso(int idCurso) {
		Curso aux = null;
		int i = 0;
		
		while(i<cursos.size() && aux == null) {
			if(cursos.get(i).getIdCurso() == idCurso) {
				aux = cursos.get(i);
			}
			
			i++;
		}
		
		return aux;
	}
	
	public boolean inscribirAlumno(int legajo, int idCurso) {
		Alumno a = traerAlumno(legajo);
		Curso c = traerCurso(idCurso);
		boolean inscripto = false;
		
		if(a != null && c != null) {
			Inscripcion nueva = new Inscripcion(a, c);
			inscripciones.add(nueva);
			inscripto = true;
		}
		
		return inscripto;
	}
	
	public void listarInscripciones() {
		for(int i = 0; i<inscripciones.size(); i++) {
			System.out.println(inscripciones.get(i));
		}
	}

	@Override
	public String toString() {
		return "Academia [nombre=" + nombre + ", alumnos=" + alumnos + ", cursos=" + cursos + ", inscripciones="
				+ inscripciones + "]";
	}
}
