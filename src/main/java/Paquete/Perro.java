package Paquete;

import java.util.Calendar;
import java.util.GregorianCalendar;

public class Perro extends Mascota{
	
	//Se establecen todos los atributos de la clase
	private Calendar fechaBanio;
	private boolean limpio;
	
	
	//Se establecen stters y getters
	public Calendar getFechaBanio() {
		return fechaBanio;
	}

	public void setFechaBanio(Calendar fechaBanio) {
		this.fechaBanio = fechaBanio;
	}

	public boolean isLimpio() {
		return limpio;
	}

	public void setLimpio(boolean limpio) {
		this.limpio = limpio;
	}

	public Perro() {
		
	}
	public Perro(String _raza, Calendar _fechaNacimiento,float _peso, String _nombre) {
		super(_raza,_fechaNacimiento,_peso,_nombre);
	}
	
	
	public Perro(String _raza, Calendar _fechaNacimiento,float _peso, String _nombre,boolean _limpio) {
		super(_raza,_fechaNacimiento,_peso,_nombre);
		this.fechaBanio=new GregorianCalendar();
		this.limpio=_limpio;
	}
	
	//Se crea metodo para baniar el perro
	private void baniar() {
		this.limpio=true;
		this.fechaBanio=new GregorianCalendar();
		
	}
	
	
	//metodo para jugar con un perro
	@Override
	public void jugar(int opcion) {

			if(opcion==1) {
				System.out.println(this.getNombre()+" recogio la pelota");
				this.limpio=false;

			}else if(opcion==2) {
				System.out.println(this.getNombre()+" salio a dar un paseo al parque");
				this.limpio=false;

			}else if(opcion==3) {
				System.out.println(this.getNombre()+" jugo con otros perros");
				this.limpio=false;

			}else if(opcion==4) {
				System.out.println(this.getNombre()+" se banio");
				baniar();
			}
		this.setUltimaInteraccion(new GregorianCalendar());

	}

}