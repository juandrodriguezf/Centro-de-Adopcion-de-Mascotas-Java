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
