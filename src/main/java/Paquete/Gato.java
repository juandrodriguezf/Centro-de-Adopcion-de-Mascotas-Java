package Paquete;

import java.util.Calendar;
import java.util.GregorianCalendar;

public class Gato extends Mascota{
	
	//se establecen atributos
	private boolean uniasLargas;
	
	//se establecen getters y setters
	public boolean isUniasLargas() {
		return uniasLargas;
	}

	public void setUniasLargas(boolean uniasLargas) {
		this.uniasLargas = uniasLargas;
	}
	
	public Gato(String _raza, Calendar _fechaNacimiento,float _peso, String _nombre) {
		super(_raza,_fechaNacimiento,_peso,_nombre);
	}
	
	public Gato(String _raza, Calendar _fechaNacimiento,float _peso, String _nombre,boolean _uniasLargas) {
		super(_raza,_fechaNacimiento,_peso,_nombre);
		this.uniasLargas=_uniasLargas;
	}
	
	//metodo para cortar unias 
	private void cortarUnias() {
		this.uniasLargas=false;
	}
	
	// metodo para jugar con un gato
	@Override
	public void jugar(int opcion) {
			
		if(opcion==1) {
			System.out.println(this.getNombre()+" se afilo las unias");
			this.uniasLargas=true;
				
		}else if(opcion==2) {
			System.out.println(this.getNombre()+" fue acariciado");
				
		}else if(opcion==3) {
			System.out.println(this.getNombre()+" se corto las unias");
			cortarUnias();	
		}
		this.setUltimaInteraccion(new GregorianCalendar());
		
	}
}
