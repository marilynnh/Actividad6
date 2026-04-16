package Actividad6_Orellana;

public class Estudiante extends Persona {

	private int legajo;
	private int añoIngreso;
	private String carrera;
	private int materiasAprob;
	
	// METODO CONSTRUCTOR
	
	public Estudiante(String nombre, String apellido, String email, int telefono, String direccion, int legajo,
			int añoIngreso, String carrera, int materiasAprob) {
		super(nombre, apellido, email, telefono, direccion);
		
		this.legajo = legajo;
		this.añoIngreso = añoIngreso;
		this.carrera = carrera;
		this.materiasAprob = materiasAprob;
	}

	public int getLegajo() {
		return legajo;
	}

	public void setLegajo(int legajo) {
		this.legajo = legajo;
	}

	public int getAñoIngreso() {
		return añoIngreso;
	}

	public void setAñoIngreso(int añoIngreso) {
		this.añoIngreso = añoIngreso;
	}

	public String getCarrera() {
		return carrera;
	}

	public void setCarrera(String carrera) {
		this.carrera = carrera;
	}

	public int getMateriasAprob() {
		return materiasAprob;
	}

	public void setMateriasAprob(int materiasAprob) {
		this.materiasAprob = materiasAprob;
	}
	
	
		@Override
	public String toString() {
		return "Estudiante [legajo=" + legajo + ", añoIngreso=" + añoIngreso + ", carrera=" + carrera
				+ ", materiasAprob=" + materiasAprob + ", getLegajo()=" + getLegajo() + ", getAñoIngreso()="
				+ getAñoIngreso() + ", getCarrera()=" + getCarrera() + ", getMateriasAprob()=" + getMateriasAprob()
				+ ", getNombre()=" + getNombre() + ", getApellido()=" + getApellido() + ", getEmail()=" + getEmail()
				+ ", getTelefono()=" + getTelefono() + ", getDireccion()=" + getDireccion() + ", getClass()="
				+ getClass() + ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
	}

		public void mostrarDatos() {
			
			System.out.println("Nombre del estudiante: "+ getNombre());
			System.out.println("Apellido del estudiante: "+ getApellido());
			System.out.println("Email del estudiante: "+ getEmail());
			System.out.println("Telefono del estudiante: "+ getTelefono());
			System.out.println("Legajo del estudiante: " + getLegajo() );
			System.out.println("Año en el que ingreso el estudiante: "+ getAñoIngreso());
			System.out.println("Carrera del estudiante: "+ getCarrera());
			System.out.println("Materias aprobadas del estudiante: "+ getMateriasAprob());

		}			

	

}
