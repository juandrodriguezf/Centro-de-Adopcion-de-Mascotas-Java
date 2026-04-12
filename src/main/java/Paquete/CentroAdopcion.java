package Paquete;


import java.util.ArrayList;
import java.util.Scanner;

public class CentroAdopcion {
	
	//Se crean atributos necesarios
	private String nombre;
	private int ganancias=0;
	private ArrayList<Persona> clientes;
	private ArrayList<Mascota> internos;	
	private ArrayList<Mascota> guarderia;
	
	//Se crean getters y setters

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getGanancias() {
		return ganancias;
	}

	public void setGanancias(int ganancias) {
		this.ganancias = ganancias;
	}

	public ArrayList<Persona> getClientes() {
		return clientes;
	}

	public void setClientes(ArrayList<Persona> clientes) {
		this.clientes = clientes;
	}

	public ArrayList<Mascota> getInternos() {
		return internos;
	}

	public void setInternos(ArrayList<Mascota> internos) {
		this.internos = internos;
	}

	public ArrayList<Mascota> getGuarderia() {
		return guarderia;
	}

	public void setGuarderia(ArrayList<Mascota> guarderia) {
		this.guarderia = guarderia;
	}
	
	//Se crea constructor de clase
	public CentroAdopcion(String _nombre) {
		this.nombre=_nombre;
		this.clientes=new ArrayList<>();
		this.guarderia=new ArrayList<>();
		this.internos=new ArrayList<>();
	}

	//Se crea metodo para mostrar mascotas internas y evitar que se adopten las mascotas de menos de un año
	public void mostrarInternos() {
		int contador=1;
		System.out.println("Las mascotas internas actualmente son: ");
		System.out.println();
		for(Mascota i:internos) {
			if(i.calcularEdad()>1) {
				System.out.println("Mascota numero "+contador);			
				System.out.println("-Nombre: "+i.getNombre());
				System.out.println("-Tipo de mascota: "+i.getClass().getSimpleName());
				System.out.println("-Raza: "+i.getRaza());
				System.out.println("-Peso: "+i.getPeso());
				contador++;
				
			}else {
				System.out.println("La mascota "+i.getNombre()+" no tiene mas de un año,no puede adoptarse");
			}
			System.out.println("");
		}
	}
	
	//Se crea metodo para rescatar una mascota
	public void rescatarMascota(Mascota mascota) {
		this.internos.add(mascota);
	}
	//Se crea metodo para dar en adopcion a una mascota
	public void darEnAdopcion(Mascota mascota,Persona persona) {
		persona.adoptarMascota(mascota);
		this.internos.remove(mascota);
	}
	
	//Se crea metodo para agregar clientes
	public void agregarCliente(Persona cliente) {
		this.clientes.add(cliente);
	}
	//Se crea metodo para buscar un cliente de la lista
	public Persona buscarCliente(String _cedula) {
		for(Persona i:clientes) {
			if(i.getCedula().equals(_cedula)) {
				return i;
			}
		}		
		System.out.println("El cliente no existe");
		return null;
	}
	//metodo para dejar una mascota en la guarderia
	public void dejarMascota(Mascota mascota) {
		this.guarderia.add(mascota);
		mascota.getDueno().getMascotas().remove(mascota);
	}
	//metodo para recoger una mascota de la guarderia
	public void recogerMascota(String nombre,Persona persona) {
		Mascota mascotaARecuperar=null;
		mascotaARecuperar=buscarMascota(nombre,this.guarderia);
		if(mascotaARecuperar!=null) {
			if(mascotaARecuperar.getDueno()==persona) {
				mascotaARecuperar.getDueno().getMascotas().add(mascotaARecuperar);
				System.out.println("Mascota recuperada");
				guarderia.remove(mascotaARecuperar);
			}else {
				System.out.println("esa mascota no le pertenece al usuario, no se la puede llevar. Accion cancelada");
			}
		}else {
			System.out.println("Accion cancelada");
		}
	}
	//metodo para jugar con un perro o gato, segun el caso
	public void interactuar(Mascota mascotaQueQuiereJugar) {
		Scanner leer=new Scanner(System.in);
		boolean condicion=true;
		if(mascotaQueQuiereJugar!=null) {
			if(mascotaQueQuiereJugar instanceof Perro) {
				do {
					System.out.println("Elija como quiere jugar con el perro");
					System.out.println("1. Tirar la pelota");
					System.out.println("2. Salir al parque");
					System.out.println("3. Jugar con otros perros");
					System.out.println("4. Baniar");
					System.out.print("Decision: ");
					try {
						int opcion=leer.nextInt();
						if(opcion==1 || opcion==2 || opcion==3 || opcion==4) {
							mascotaQueQuiereJugar.jugar(opcion);
							condicion=false;
						}else {
							throw new Exception();
						}
					}catch(Exception e) {
						System.out.println("opcion no valida");
						leer=new Scanner(System.in);
					}
				}while(condicion==true);
			}else if(mascotaQueQuiereJugar instanceof Gato) {
				do {
					System.out.println("Elija como quiere jugar con el Gato");
					System.out.println("1. Afilar unias");
					System.out.println("2. Acariciar");
					System.out.println("3. Cortar Unias");
					System.out.print("Decision: ");
					try {
						int opcion=leer.nextInt();
						if(opcion==1 || opcion==2 || opcion==3) {
							mascotaQueQuiereJugar.jugar(opcion);
							condicion=false;
						}else {
							throw new Exception();
						}
					}catch(Exception e) {
						System.out.println("opcion no valida. Vuelva a digitar los datos");
						leer=new Scanner(System.in);
					}
				}while(condicion==true);
			}
			this.ganancias=this.ganancias+10;
			System.out.println("El acumulado de ganacias del centro es: "+this.ganancias);
		}else {
			System.out.println("Esa mascota no se encuentra en la guarderia. Accion cancelada");
		}
	}
	
	
	//Metodo para mostrar todas las adopciones hasta ahora
	public void mostrarAdopciones() {
		for(Persona i:clientes) {
			int contador=1;
			i.mostrarMascotas();
			System.out.println("Las mascotas que "+i.getNombre()+" tiene en la guarderia son: ");
			for(Mascota j:guarderia) {				
				if(j.getDueno()==i) {
					System.out.println("Mascota numero "+contador);
					System.out.println("Tipo mascota: "+j.getClass().getSimpleName());
					System.out.println("Nombre: "+j.getNombre());
					System.out.println("Raza: "+j.getRaza());
					System.out.println("Peso: "+j.getPeso());
					System.out.println("Edad "+j.calcularEdad());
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
	}
	//metodo para mostrar las mascotas en la guarderia
	public void mostrarGuarderia() {
		System.out.println("Las mascotas en la guarderia actualmente son: ");
		for(Mascota i:guarderia) {
			String duenoNombre = (i.getDueno() != null) ? i.getDueno().getNombre() : "Sin dueño";
			System.out.println("- "+i.getNombre()+", un "+i.getClass().getSimpleName()+" cuyo dueno es "+duenoNombre);
		}
	}
	//metodo para buscar una mascota
	public Mascota buscarMascota(String nombre,ArrayList<Mascota> lista) {
		for(Mascota i:lista) {
			if(i.getNombre().equals(nombre)) {
				return i;
			}
		}
		System.out.println("La mascota no existe");
		return null;
	}
	
	
}