package Actividad6_Orellana;

public class Main {
public static void main(String[] args) {
	
	Estudiante estudiante1 = new Estudiante("Perla","Orellana","perla123@gmail.com",1165438791,
			"MZN 5,CASA 48",8,2020,"Gatronomia",5);
			
	//(String nombre, String apellido, String email, int telefono, String direccion, int legajo,
					//int añoIngreso, String carrera, int materiasAprob)
	
	
	System.out.println("==DATOS DEL ESTUDIANTE==");
	estudiante1.mostrarDatos();
	
	
}
}
