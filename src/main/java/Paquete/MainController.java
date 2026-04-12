package Paquete;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.Modality;
import javafx.scene.control.Button;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.Label;
import javafx.scene.control.ComboBox;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.util.ArrayList;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;

public class MainController {

    private CentroAdopcion centroDeAdopcion;
    private ObservableList<Mascota> observableMascotas;

    @FXML
    private Button btnRescatar;
    @FXML
    private Button btnAdoptar;
    @FXML
    private Button btnGuarderia;
    @FXML
    private Button btnInteractuar;
    @FXML
    private Button btnCambiarNombre;
    @FXML
    private Button btnVer;
    @FXML
    private Button btnGuardar;

    @FXML
    private TableView<Mascota> tablaMascotas;
    @FXML
    private TableColumn<Mascota, String> colNombre;
    @FXML
    private TableColumn<Mascota, String> colTipo;
    @FXML
    private TableColumn<Mascota, String> colRaza;
    @FXML
    private TableColumn<Mascota, Float> colPeso;
    @FXML
    private TableColumn<Mascota, Integer> colEdad;

    @FXML
    private Label lblGanancias;
    @FXML
    private ComboBox<String> cbFiltroTipo;
    @FXML
    private Label lblContador;

    @FXML
    public void initialize() {
        // Inicializar el modelo
        centroDeAdopcion = new CentroAdopcion("Mi Centro de Adopción");
        
        // Configurar Columnas de la Tabla
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colRaza.setCellValueFactory(new PropertyValueFactory<>("raza"));
        colPeso.setCellValueFactory(new PropertyValueFactory<>("peso"));
        colEdad.setCellValueFactory(new PropertyValueFactory<>("edad"));

        // Cargar Mascotas
        try (ObjectInputStream lecturaMascota = new ObjectInputStream(new FileInputStream("adopcion.bin"))) {
            ArrayList<Mascota> misMascotas = (ArrayList<Mascota>) lecturaMascota.readObject();
            centroDeAdopcion.setInternos(misMascotas);
            System.out.println("Mascotas cargadas.");
        } catch (Exception e) {
            System.out.println("No se encontraron mascotas previas.");
        }

        // Cargar Clientes
        try (ObjectInputStream lecturaClientes = new ObjectInputStream(new FileInputStream("clientes.bin"))) {
            ArrayList<Persona> misClientes = (ArrayList<Persona>) lecturaClientes.readObject();
            centroDeAdopcion.setClientes(misClientes);
            System.out.println("Clientes cargados.");
        } catch (Exception e) {
            System.out.println("No se encontraron clientes previos.");
        }

        // Inicializar lista observable y vincular a la tabla
        configurarFiltro();
        actualizarObservableList();
        actualizarGanancias();
    }

    private void configurarFiltro() {
        cbFiltroTipo.getItems().addAll("Todos", "Perro", "Gato");
        cbFiltroTipo.getSelectionModel().selectFirst();

        cbFiltroTipo.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            actualizarObservableList();
        });
    }

    private void actualizarGanancias() {
        lblGanancias.setText("Ganancias: $" + centroDeAdopcion.getGanancias());
    }

    private void actualizarObservableList() {
        ArrayList<Mascota> listaFiltrada = new ArrayList<>();
        String filtro = cbFiltroTipo.getValue();

        for (Mascota m : centroDeAdopcion.getInternos()) {
            if (filtro == null || "Todos".equals(filtro)) {
                listaFiltrada.add(m);
            } else if ("Perro".equals(filtro) && m instanceof Perro) {
                listaFiltrada.add(m);
            } else if ("Gato".equals(filtro) && m instanceof Gato) {
                listaFiltrada.add(m);
            }
        }

        if (observableMascotas == null) {
            observableMascotas = FXCollections.observableArrayList(listaFiltrada);
            tablaMascotas.setItems(observableMascotas);
        } else {
            observableMascotas.setAll(listaFiltrada);
        }

        lblContador.setText("Total: " + listaFiltrada.size());
        actualizarGanancias();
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
                actualizarObservableList();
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

            // Actualizar tabla después de posibles adopciones
            actualizarObservableList();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    protected void onGuarderiaClick() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("guarderia.fxml"));
            Parent root = loader.load();

            GuarderiaController controller = loader.getController();
            controller.setCentroAdopcion(this.centroDeAdopcion);

            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle("Gestión de Guardería");
            stage.setScene(new Scene(root));
            stage.showAndWait();

            // Actualizar tabla después de cambios en guardería
            actualizarObservableList();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    protected void onInteractuarClick() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("interactuar.fxml"));
            Parent root = loader.load();

            InteractuarController controller = loader.getController();
            controller.setCentroAdopcion(this.centroDeAdopcion);

            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle("Interactuar con Mascota");
            stage.setScene(new Scene(root));
            stage.showAndWait();

            // Actualizar tabla después de interacciones
            actualizarObservableList();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    protected void onCambiarNombreClick() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("cambiarNombre.fxml"));
            Parent root = loader.load();

            CambiarNombreController controller = loader.getController();
            controller.setCentroAdopcion(this.centroDeAdopcion);

            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle("Cambiar Nombre de Mascota");
            stage.setScene(new Scene(root));
            stage.showAndWait();

            // Actualizar tabla después de cambio de nombre
            actualizarObservableList();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    protected void onVerClick() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("verAdopciones.fxml"));
            Parent root = loader.load();

            VerAdopcionesController controller = loader.getController();
            controller.setCentroAdopcion(this.centroDeAdopcion);

            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle("Historial de Adopciones");
            stage.setScene(new Scene(root));
            stage.showAndWait();

        } catch (IOException e) {
            e.printStackTrace();
        }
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
