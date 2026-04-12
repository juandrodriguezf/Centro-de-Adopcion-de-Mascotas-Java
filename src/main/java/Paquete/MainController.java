package Paquete;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.Modality;
import javafx.scene.control.Button;
import javafx.application.Platform;
import java.util.ArrayList;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;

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
        
        // Cargar Mascotas
        try {
            ObjectInputStream lecturaMascota = new ObjectInputStream(new FileInputStream("adopcion.bin"));
            ArrayList<Mascota> misMascotas = (ArrayList<Mascota>) lecturaMascota.readObject();
            lecturaMascota.close();
            centroDeAdopcion.setInternos(misMascotas);
            System.out.println("Mascotas cargadas.");
        } catch (Exception e) {
            System.out.println("No se encontraron mascotas previas.");
        }

        // Cargar Clientes
        try {
            ObjectInputStream lecturaClientes = new ObjectInputStream(new FileInputStream("clientes.bin"));
            ArrayList<Persona> misClientes = (ArrayList<Persona>) lecturaClientes.readObject();
            lecturaClientes.close();
            centroDeAdopcion.setClientes(misClientes);
            System.out.println("Clientes cargados.");
        } catch (Exception e) {
            System.out.println("No se encontraron clientes previos.");
        }
    }

    @FXML
    protected void onRescatarClick() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("rescatar.fxml"));
            Parent root = loader.load();
            
            RescatarController controller = loader.getController();
            
            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle("Rescatar Nueva Mascota");
            stage.setScene(new Scene(root));
            stage.showAndWait();
            
            Mascota nuevaMascota = controller.getMascotaRescatada();
            if (nuevaMascota != null) {
                centroDeAdopcion.rescatarMascota(nuevaMascota);
                System.out.println("Mascota rescatada añadida: " + nuevaMascota.getNombre());
            }
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    protected void onAdoptarClick() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("adoptar.fxml"));
            Parent root = loader.load();
            
            AdoptarController controller = loader.getController();
            controller.setCentroAdopcion(this.centroDeAdopcion);
            
            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle("Adoptar Mascota");
            stage.setScene(new Scene(root));
            stage.showAndWait();
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    protected void onVerClick() {
        System.out.println("--- Adopciones Realizadas ---");
        centroDeAdopcion.mostrarAdopciones();
    }

    @FXML
    protected void onGuardarClick() {
        System.out.println("Guardando datos y saliendo...");
        try {
            // Guardar Mascotas Internas
            ObjectOutputStream archivoMascotas = new ObjectOutputStream(new FileOutputStream("adopcion.bin"));
            archivoMascotas.writeObject(centroDeAdopcion.getInternos());
            archivoMascotas.close();

            // Guardar Clientes (Personas)
            ObjectOutputStream archivoClientes = new ObjectOutputStream(new FileOutputStream("clientes.bin"));
            archivoClientes.writeObject(centroDeAdopcion.getClientes());
            archivoClientes.close();
            
            System.out.println("Datos guardados exitosamente.");
        } catch (Exception e) {
            e.printStackTrace();
        }
        Platform.exit();
    }
}
