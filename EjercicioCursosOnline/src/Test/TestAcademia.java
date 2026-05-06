package Test;

import Modules.Academia;
import java.time.LocalDate;

public class TestAcademia {
	public static void main(String[] args) {
		try {
			Academia academia = new Academia("Coder premium");
			
			academia.agregarAlumno("Agustin", 21);
			academia.agregarAlumno("Facundo", 20);
			academia.agregarAlumno("Chiara", 17);
			
			academia.agregarCurso("Java inicial", LocalDate.of(2026, 5, 10), 30);
			academia.agregarCurso("Programacion Orientada a Objetos", LocalDate.of(2026, 5, 15), 20);
			
			academia.inscribirAlumno(0, 0);
			academia.inscribirAlumno(0, 1);
			
			academia.inscribirAlumno(1, 0);
			academia.inscribirAlumno(1, 1);
			
			academia.inscribirAlumno(2, 0);
			
			System.out.println(academia);
			
			System.out.println("\n\nINSCRIPCIONES:");
			academia.listarInscripciones();
		}catch (Exception e) {
			// TODO: handle exception
			System.out.println(e.getMessage());
		}
	}
}
