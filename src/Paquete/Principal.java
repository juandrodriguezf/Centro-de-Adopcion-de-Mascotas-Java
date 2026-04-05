package Paquete;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.InputMismatchException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedWriter;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;


public class Principal {

	public static Calendar horaActual = Calendar.getInstance();
	public static Calendar fechaActual = Calendar.getInstance();
	
	public static void main(String[] args){
		
		//Se crea un scanner para leer datos de la consola y otras variables
		Scanner leer=new Scanner(System.in);
		System.out.print("Digite el nombre del centro de adopcion: ");
		String nombreCentro=leer.nextLine();
		CentroAdopcion centroDeAdopcion=new CentroAdopcion(nombreCentro);
		boolean condicion=true;
		String decision;
		
		try {
			//Se traen las mascotas del archivo
			ObjectInputStream lecturaMascota=new ObjectInputStream(new FileInputStream("adopcion.bin"));
			ArrayList<Mascota> misMascotas=new ArrayList<Mascota>();
			misMascotas=(ArrayList<Mascota>) lecturaMascota.readObject();
			lecturaMascota.close();
			centroDeAdopcion.setInternos(misMascotas);
		}catch (FileNotFoundException e) {
			e.printStackTrace();
			
			System.out.println("No existe un archivo de donde se puedan leer las mascotas internas hasta ahora...");
			System.out.println("Una vez le de a la opcion de guaradar y salir, el archivo se creara y esta funcion estara disponible");
		}
		catch(Exception e) {
			e.printStackTrace();
			registrarExcepcion(e);
			
		}
		
		do {
			espacio();
			menu(centroDeAdopcion);
			decision=leer.nextLine();
			switch(decision) {
				case "1":{
					rescatarUnaMascota(leer,centroDeAdopcion);			
					break;
				}
				case "2":{
					adoptarUnaMascota(leer,centroDeAdopcion);
					break;
				}
				case "3":{
					cambiarNombreDeUnaMascota(leer,centroDeAdopcion);
					break;
				}
				case "4":{
					dejarORecuperarMascota(leer,centroDeAdopcion);
					
					break;
					
				}
				case "5":{
					interactuarMascota(leer,centroDeAdopcion);
					break;
				}
				case "6":{
					centroDeAdopcion.mostrarAdopciones();
					break;
				}
				case "7":{
					ArrayList<Mascota> mascotasAGuardar=new ArrayList<Mascota>();
					mascotasAGuardar=centroDeAdopcion.getInternos();
					try {
						ObjectOutputStream archivo=new ObjectOutputStream(new FileOutputStream("adopcion.bin"));
						archivo.writeObject(mascotasAGuardar);
						archivo.close();
						condicion=false;
					}catch(Exception e) {
						e.printStackTrace();
						registrarExcepcion(e);
						
					}
					
					break;
				}
			}
		}while(condicion==true);
		
	}
	
	//Funcion de interfaz
	public static void menu(CentroAdopcion centroDeAdopcion) {
		System.out.println("Bienvenido al cento de adopcion "+centroDeAdopcion.getNombre());
		System.out.println("1. Rescatar Mascota.");
		System.out.println("2. Adoptar Mascota.");
		System.out.println("3. Cambiar nombre de una mascota.");
		System.out.println("4. dejar o recuperar mascota.");
		System.out.println("5. Interactuar con mascota.");
		System.out.println("6. mostrar todas las adopciones.");
		System.out.println("7. Guardar y salir.");
		System.out.print("Decision: ");
	}
	//Funcion para hacer un espacio en la consola
	public static void espacio() {
		System.out.println("");
		System.out.println("");
		
		
	}
	//Fucnion para rescatar una mascota
	public static void rescatarUnaMascota(Scanner leer, CentroAdopcion centroDeAdopcion) {
		
			espacio();
			boolean condicion1=true;
			String nombreMascota;
			String razaMascota;
			float pesoMascota=0;
			int diaMascota=0;
			int mesMascota=0;
			int anioMascota=0;
			//Se crea un calendario
			Calendar nacimientoMascota = new GregorianCalendar();
			
			//Se preguntan datos de la mascota
			
			System.out.print("digite el nombre de la mascota rescatada: ");
			nombreMascota=leer.nextLine();
			
			System.out.print("digite la raza de la mascota: ");
			razaMascota=leer.nextLine();
			do {
				//Se verifica si los datos fueron bien puestos
				try {
					System.out.print("digite el peso de la mascota (en Kg): ");
					pesoMascota=leer.nextFloat();
					System.out.print("Digite su dia de nacimiento: ");
					diaMascota=leer.nextInt();
					if(diaMascota > 30) {
						throw new Exception("Los dias no pueden superar a 30");
					}
					System.out.print("Digite su mes de nacimiento (en numero): ");
					mesMascota=leer.nextInt();
					if(mesMascota > 12) {
						throw new Exception("Los meses no pueden superar a 12");
					}
					System.out.print("Digite su anio de nacimiento: ");
					anioMascota=leer.nextInt();
					if(anioMascota > 2023) {
						throw new Exception("No puede superar el año actual");
					}
					break;
				} catch (Exception e) {
					
					registrarExcepcion(e);
					System.out.println("Ha ocurrido un error. Vuelva a digitar los datos desde el peso");
					leer = new Scanner(System.in);
					
				}
			} while (true);	
			leer.nextLine();
			//Se crea la mascota
			nacimientoMascota.set(anioMascota, mesMascota, diaMascota);
			Mascota mascotaRescatada = null;
			String decisionMascota;
			System.out.println("digite si la mascota rescatada es un perro o un gato");
			do {
				System.out.print("La mascota es un: ");
				decisionMascota=leer.nextLine();
				if(decisionMascota.equals("gato")) {
					condicion1=false;
					mascotaRescatada=new Gato(razaMascota, nacimientoMascota,pesoMascota,nombreMascota,true);
				}else if(decisionMascota.equals("perro")) {
					condicion1=false;
					mascotaRescatada=new Perro(razaMascota, nacimientoMascota,pesoMascota,nombreMascota,false);
				}else {
					System.out.println("Opcion no valida vuelva a digitar los datos");
				}
			}while(condicion1==true);
			try {
				int edadMascota=mascotaRescatada.calcularEdad();
				if(edadMascota>30) {
					throw new Exception();
				}
				centroDeAdopcion.rescatarMascota(mascotaRescatada);
				System.out.println(mascotaRescatada.getClass().getSimpleName()+" rescatado");
			}catch(Exception e) {
				registrarExcepcion(e);
				System.out.println("Esta mascota esta demasiado vieja para estar viva. Accion cancelada");
			}
			
			
		}

	
	
	//Metodo para crear una persona
	public static Persona crearPersona(Scanner leer) {
		String nombrePersona;
		int edadPersona=0;
		String residenciaPersona;
		String cedulaPersona;
		//Se preguntan datos de la persona
		do {
			System.out.print("Digite su nombre: ");
			nombrePersona=leer.nextLine();
			
			try {
			System.out.print("Digite su edad: ");	
			edadPersona=leer.nextInt();
			leer.nextLine();
			break;
			}catch(Exception e ) {
				registrarExcepcion(e);
				System.out.print("Digitar numero no palabra. Se le volveran a pedir todos los datos del usuario");
				System.out.println("");
				leer = new Scanner(System.in);
			}
		} while(true);
		System.out.print("Digite su residencia: ");
		residenciaPersona=leer.nextLine();
		do {
			try {
				System.out.print("Digite su cedula: ");
				cedulaPersona=leer.nextLine();
				if(cedulaPersona.length()!=10) {
					throw new Exception();
				}
				break;
			}catch(Exception e) {
				registrarExcepcion(e);
				System.out.println("Cedula no valida. Esta cedula no tiene 10 caracteres. Vuelvala a digitarla");
			}
		}while(true);
		
		
		
		//Se crea la persona
		Persona nuevoCliente=new Persona(nombrePersona,edadPersona,residenciaPersona,cedulaPersona);
		return nuevoCliente;
		}
	
	//Metodo para adoptar una mascota
	public static void adoptarUnaMascota(Scanner leer, CentroAdopcion centroDeAdopcion) {
		espacio();
		String cedulaCliente;
		System.out.print("Digite la cedula del cliente: ");
		cedulaCliente=leer.nextLine();
		Persona adoptador=new Persona();
		adoptador=centroDeAdopcion.buscarCliente(cedulaCliente);
		//Si el cliente no existe, se crea
		if(adoptador==null) {
			System.out.println("Al parecer, esta cedula no se ha registrado... Se le pediran sus datos para registrarla");
			adoptador=crearPersona(leer);
			centroDeAdopcion.agregarCliente(adoptador);
		}
		String decision;
		centroDeAdopcion.mostrarInternos();
		//Se pregunta que mascota se quiere adoptar
		System.out.print("Digite el nombre de la mascota que le gustaria adoptar: ");
		try {
			decision=leer.nextLine();
			Mascota mascotaAdoptada=null;
			mascotaAdoptada=centroDeAdopcion.buscarMascota(decision,centroDeAdopcion.getInternos());
			if(mascotaAdoptada==null) {
				throw new Exception();
			}else {
				if(mascotaAdoptada.calcularEdad()<=1) {
					System.out.println("Adopcion no disponible. El "+mascotaAdoptada.getClass().getSimpleName()+" es muy joven.");
					throw new Exception();
				}else {
					//Se adopta la mascota
					System.out.println("La mascota adoptada es: "+mascotaAdoptada.getNombre());
					System.out.println("El nuevo dueno es: "+adoptador.getNombre());
					centroDeAdopcion.darEnAdopcion(mascotaAdoptada, adoptador);
					
				}
				
			}
		}catch(Exception e) {
			registrarExcepcion(e);
			System.out.println("Accion cancelada");
		}
			
		
	}
	//Funcion para cambiar nombre de una mascota
	public static void cambiarNombreDeUnaMascota(Scanner leer,CentroAdopcion centroDeAdopcion) {
		espacio();
		String cedulaCliente;
		//Se pregunta la cedula y se verifica si ya esta registrado
		System.out.print("Digite su cedula      (si todavia no esta registrado se cancelara la accion): ");
		cedulaCliente=leer.nextLine();
		Persona duenoMascota=new Persona();
		duenoMascota=centroDeAdopcion.buscarCliente(cedulaCliente);
		if(duenoMascota==null) {
			System.out.println("Todavia no se ha registrado");
		}else {
			String mascotaNombreACambiar;
			duenoMascota.mostrarMascotas();
			//Se pregunta a que mascota se le quiere cambiar el nombre
			System.out.print("digite el nombre de la mascota a la cual quiere cambiar el nombre: ");
			mascotaNombreACambiar=leer.nextLine();
			Mascota mascotaBuscada=null;
			mascotaBuscada=duenoMascota.buscarMascota(mascotaNombreACambiar);
			if(mascotaBuscada!=null) {
				String nuevoNombreMascota;
				System.out.print("Digite el nuevo nombre: ");
				nuevoNombreMascota=leer.nextLine();
				//Se cambia el nombre de la mascota
				duenoMascota.cambiarNombreMascota(mascotaBuscada, nuevoNombreMascota);
			}else {
				System.out.println("Accion cancelada");
			}
		}
		
	}
	//metodo para dejar o sacar una mascota de la guarderia
	public static void dejarORecuperarMascota(Scanner leer, CentroAdopcion centroDeAdopcion) {
		espacio();
		boolean condicion2=true;
		System.out.print("Digite su cedula: ");
		String usuarioBuscado=leer.nextLine();
		Persona usuarioEnRegistro=new Persona();
		//Se verifica que el cliente si exista
		usuarioEnRegistro=centroDeAdopcion.buscarCliente(usuarioBuscado);
		if(usuarioEnRegistro!=null) {
			do {
				
				System.out.println("Digite si desea dejar o recuperar una de sus mascotas (digite dejar o recuperar)");
				String decision2=leer.nextLine();
				if(decision2.equals("dejar")) {
					usuarioEnRegistro.mostrarMascotas();
					System.out.print("Digite cual de se sus mascotas quiere dejar: ");
					String mascotaADejar=leer.nextLine();
					Mascota mascotaBuscada=new Perro();
					//Se verifica que la mascota buscada si exista
					mascotaBuscada=usuarioEnRegistro.buscarMascota(mascotaADejar);
					if(mascotaBuscada!=null) {
						centroDeAdopcion.dejarMascota(mascotaBuscada);
						System.out.println("La mascota se dejo en la guarderia");
						
					}else {
						System.out.println("Accion cancelada");
					}
					condicion2=false;
				}else if(decision2.equals("recuperar")) {
					centroDeAdopcion.mostrarGuarderia();
					System.out.print("Digite el nombre de la mascota que quiere recuperar: ");
					String mascotaRecuperada=leer.nextLine();
					centroDeAdopcion.recogerMascota(mascotaRecuperada, usuarioEnRegistro);
					condicion2=false;
				}else {
					System.out.println("Opcion no valida. Vuelva a digitar los datos");
				}
			}while(condicion2==true);
		}else {
			System.out.println("Accion cancelada");
		}
		
	}
	//Metodo para juqar con una mascota en la guarderia
	public static void interactuarMascota(Scanner leer, CentroAdopcion centroDeAdopcion) {
		System.out.println("Las mascotas en el centro de adopcion son:");
		
		for(Mascota j:centroDeAdopcion.getGuarderia()) {
			System.out.println("- "+j.getNombre()+", un "+j.getClass().getSimpleName());
		}
		//Se pide el nombre de la mascota con la que se quiere jugar
		System.out.print("digite el nombre de la mascota con la que quiera jugar: ");
		String MascotaQueJuega=leer.nextLine();
		Mascota mascotaQueQuiereJugar=null;
		
		mascotaQueQuiereJugar=centroDeAdopcion.buscarMascota(MascotaQueJuega,centroDeAdopcion.getGuarderia());
		centroDeAdopcion.interactuar(mascotaQueQuiereJugar);
	}
	
	public static void registrarExcepcion(Exception e) {
		
		DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        Date date = new Date();
        String fechaHora = dateFormat.format(date);
	
		String descripcion = e.getMessage();
		
		// Escribe la información en el archivo "excepciones.txt"
        try (FileWriter fileWriter = new FileWriter("excepciones.txt", true);
            PrintWriter printWriter = new PrintWriter(fileWriter)) {
            printWriter.println("Fecha/Hora: " + fechaHora);
            printWriter.println("Descripción: " + descripcion);
            printWriter.println("----------------------------------------");
        } catch (IOException j) {
            j.printStackTrace();
        }
		
	}
	
}
