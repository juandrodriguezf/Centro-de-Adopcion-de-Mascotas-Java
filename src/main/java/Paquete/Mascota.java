package Paquete;

import java.io.Serializable;
import java.util.Calendar;
import java.util.GregorianCalendar;

public abstract class Mascota implements Serializable{
		
	//Se crean atributos
	private String raza;
	private Calendar fechaNacimiento;
	private float peso=0;
	private String nombre;
	private Calendar fechaAdopcion;
	private Calendar ultimaInteraccion;
	private Persona dueno;
	
	//getters y setters de clase
	public String getRaza() {
		return raza;
	}

	public void setRaza(String raza) {
		this.raza = raza;
	}

	public Calendar getFechaNacimiento() {
		return fechaNacimiento;
	}

	public void setFechaNacimiento(Calendar fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}

	public float getPeso() {
		return peso;
	}

	public void setPeso(float peso) {
		this.peso = peso;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Calendar getFechaAdopcion() {
		return fechaAdopcion;
	}

	public void setFechaAdopcion(Calendar fechaAdopcion) {
		this.fechaAdopcion = fechaAdopcion;
	}

	public Calendar getUltimaInteraccion() {
		return ultimaInteraccion;
	}

	public void setUltimaInteraccion(Calendar ultimaInteraccion) {
		this.ultimaInteraccion = ultimaInteraccion;
	}

	public Persona getDueno() {
		return dueno;
	}

	public void setDueno(Persona dueno) {
		this.dueno = dueno;
	}
	
	// Métodos para JavaFX TableView
	public String getTipo() {
		return this.getClass().getSimpleName();
	}

	public int getEdad() {
		return calcularEdad();
	}
	
	
	//construtores de clase
	public Mascota (String _raza, Calendar _fechaNacimiento,float _peso, String _nombre) {
		super();
		this.raza=_raza;
		this.peso=_peso;
		this.nombre=_nombre;
		this.fechaNacimiento=_fechaNacimiento;
		this.fechaAdopcion = new GregorianCalendar();
		
		
	}
	
	public Mascota() {
		
	}
	
	//metodo para calcular edad
	public int calcularEdad() {
		
		Calendar calendar = Calendar.getInstance();
		
		long diffInMillis = calendar.getTimeInMillis() - this.fechaNacimiento.getTimeInMillis();
		long diffInDays = diffInMillis / (24 * 60 * 60 * 1000);
		int diffInYears = Math.toIntExact(diffInDays) / 365;

		return diffInYears;
	}
	
	public abstract void jugar(int opcion);

	@Override
	public String toString() {
		return nombre + " (" + this.getClass().getSimpleName() + ") - " + raza + " - Peso: " + peso + "kg - Edad: " + calcularEdad();
	}
}
