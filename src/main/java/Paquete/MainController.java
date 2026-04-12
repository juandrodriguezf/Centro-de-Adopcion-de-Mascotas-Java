package Paquete;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.application.Platform;
import java.util.ArrayList;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class MainController {

    private CentroAdopcion centroDeAdopcion;

    @FXML
    private Button btnRescatar;
    @FXML
    private Button btnAdoptar;
    @FXML
    private Button btnVer;
    @FXML
    private Button btnGuardar;

    @FXML
    public void initialize() {
        // Inicializar el modelo
        centroDeAdopcion = new CentroAdopcion("Mi Centro de Adopción");
        
        // Intentar cargar datos existentes (lógica migrada de Principal.java)
        try {
            ObjectInputStream lecturaMascota = new ObjectInputStream(new FileInputStream("adopcion.bin"));
            ArrayList<Mascota> misMascotas = (ArrayList<Mascota>) lecturaMascota.readObject();
            lecturaMascota.close();
            centroDeAdopcion.setInternos(misMascotas);
            System.out.println("Datos cargados correctamente.");
        } catch (Exception e) {
            System.out.println("No se encontraron datos previos o hubo un error al cargar.");
        }
    }

    @FXML
    protected void onRescatarClick() {
        System.out.println("Acción: Rescatar Mascota (Próximamente)");
    }

    @FXML
    protected void onAdoptarClick() {
        System.out.println("Acción: Adoptar Mascota (Próximamente)");
    }

    @FXML
    protected void onVerClick() {
        System.out.println("Acción: Mostrar Adopciones");
        centroDeAdopcion.mostrarAdopciones();
    }

    @FXML
    protected void onGuardarClick() {
        System.out.println("Guardando datos y saliendo...");
        try {
            ObjectOutputStream archivo = new ObjectOutputStream(new FileOutputStream("adopcion.bin"));
            archivo.writeObject(centroDeAdopcion.getInternos());
            archivo.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        Platform.exit();
    }
}
