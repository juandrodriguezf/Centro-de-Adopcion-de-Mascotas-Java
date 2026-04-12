package Paquete;

import java.util.ArrayList;
import java.io.Serializable;

public class Persona implements Serializable {
	
	//Se establecen los atributos necesarios
	private String nombre;
	private int edad=0;
	private String residencia;
	private String cedula;
	private ArrayList<Mascota> mascotas;
	
	
	
	//Se establecen getters y setters necesarios
	
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public String getResidencia() {
		return residencia;
	}

	public void setResidencia(String residencia) {
		this.residencia = residencia;
	}

	public String getCedula() {
		return cedula;
	}

	public void setCedula(String cedula) {
		this.cedula = cedula;
	}

	public ArrayList<Mascota> getMascotas() {
		return mascotas;
	}

	public void setMascotas(ArrayList<Mascota> mascotas) {
		this.mascotas = mascotas;
	}
	
	//Se crean constructores
	public Persona() {
		this.mascotas=new ArrayList<>();
	}

	public Persona(String _nombre,int _edad,String _residencia, String _cedula) {
		this.nombre=_nombre;
		this.edad=_edad;
		this.residencia=_residencia;
		this.cedula=_cedula;
		this.mascotas=new ArrayList<>();
	}
	
	//Se crea metodo para adoptar mascota
	public void adoptarMascota(Mascota mascota) {
			mascotas.add(mascota);
			mascota.setDueno(this);					
	}
	//Se cre metodo que busca mascota
	public Mascota buscarMascota(String _nombre) {
		
		for(Mascota i:mascotas) {
			if(i.getNombre().equals(_nombre)) {
				return i;
			}
		}		
		System.out.println("La mascota no existe");
		return null;
		
	}
	
	//Se crea metodo para cambiar de nombre a una mascota
	public void cambiarNombreMascota(Mascota mascota, String nuevoNombre) {
		mascota.setNombre(nuevoNombre);
		System.out.println("nombre cambiado exitosamente");
		
	}
	
	//Se crea metodo para mostrar todas las mascotas
	public void mostrarMascotas() {
		int contador=1;
		System.out.println("Las mascotas que "+this.nombre+" tiene con el actualmente son: ");
		for(Mascota f: mascotas) {
			System.out.println("Mascota numero "+contador);
			System.out.println("tipo de mascota: "+f.getClass().getSimpleName());
			System.out.println("Nombre: "+f.getNombre());
			System.out.println("Raza: "+f.getRaza());
			System.out.println("Peso: "+f.getPeso());
			System.out.println("Edad "+f.calcularEdad());
			System.out.println("");
			try {
	            Thread.sleep(2000);
	        } catch (InterruptedException e) {
	            e.printStackTrace();
	        }
			contador++;
		}
	}
	
	
}