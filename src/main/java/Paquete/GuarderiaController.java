package Paquete;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListView;
import javafx.scene.control.Button;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

public class GuarderiaController {

    @FXML private ComboBox<String> cbDuenos;
    @FXML private Label lblDuenoDejar;
    @FXML private ComboBox<String> cbMascotasDueno;
    @FXML private Button btnDejar;

    @FXML private ListView<String> lvGuarderia;
    @FXML private TextField txtCedulaRecoger;
    @FXML private Button btnRecoger;

    private CentroAdopcion centroDeAdopcion;
    private Persona duenoActual;

    public void setCentroAdopcion(CentroAdopcion centro) {
        this.centroDeAdopcion = centro;
        cargarDuenos();
        cargarGuarderia();
        configurarSeleccionGuarderia();

        cbDuenos.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null && !newVal.startsWith("(")) {
                String cedula = extraerCedula(newVal);
                duenoActual = centroDeAdopcion.buscarCliente(cedula);
                if (duenoActual != null) {
                    lblDuenoDejar.setText("Dueño: " + duenoActual.getNombre());
                    cargarMascotasDelDueno();
                }
            }
        });
    }

    private void cargarDuenos() {
        cbDuenos.getItems().clear();
        if (centroDeAdopcion.getClientes().isEmpty()) {
            cbDuenos.getItems().add("(No hay dueños registrados)");
            cbDuenos.setDisable(true);
        } else {
            for (Persona p : centroDeAdopcion.getClientes()) {
                cbDuenos.getItems().add(p.getNombre() + " (" + p.getCedula() + ")");
            }
            cbDuenos.setDisable(false);
        }
    }

    private String extraerCedula(String texto) {
        return texto.substring(texto.lastIndexOf("(") + 1, texto.lastIndexOf(")"));
    }

    private void cargarMascotasDelDueno() {
        cbMascotasDueno.getItems().clear();
        if (duenoActual == null || duenoActual.getMascotas().isEmpty()) {
            cbMascotasDueno.getItems().add("(Sin mascotas registradas)");
            cbMascotasDueno.setDisable(true);
            btnDejar.setDisable(true);
        } else {
            for (Mascota m : duenoActual.getMascotas()) {
                cbMascotasDueno.getItems().add(m.getNombre() + " - " + m.getClass().getSimpleName());
            }
            cbMascotasDueno.setDisable(false);
            cbMascotasDueno.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
                btnDejar.setDisable(newVal == null || newVal.startsWith("("));
            });
        }
    }

    private void cargarGuarderia() {
        lvGuarderia.getItems().clear();
        for (Mascota m : centroDeAdopcion.getGuarderia()) {
            String duenoNombre = (m.getDueno() != null) ? m.getDueno().getNombre() : "Sin dueño";
            lvGuarderia.getItems().add(m.getNombre() + " - " + m.getClass().getSimpleName() + " (Dueño: " + duenoNombre + ")");
        }
    }

    private void configurarSeleccionGuarderia() {
        lvGuarderia.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            btnRecoger.setDisable(newVal == null);
        });
    }

    @FXML
    private void onDejarClick() {
        if (duenoActual == null || cbMascotasDueno.getSelectionModel().getSelectedItem() == null) {
            mostrarAlerta("Error", "Seleccione una mascota para dejar en guardería.");
            return;
        }

        String seleccion = cbMascotasDueno.getSelectionModel().getSelectedItem();
        String nombreMascota = seleccion.split(" - ")[0];

        Mascota mascota = duenoActual.buscarMascota(nombreMascota);
        if (mascota != null) {
            centroDeAdopcion.dejarMascota(mascota);
            mostrarInformacion("Guardería", "La mascota " + mascota.getNombre() + " ha sido dejada en guardería.");
            cargarGuarderia();

            // Limpiar selección
            cbMascotasDueno.getItems().clear();
            cbMascotasDueno.setDisable(true);
            btnDejar.setDisable(true);
            lblDuenoDejar.setText("Dueño: " + duenoActual.getNombre());
        } else {
            mostrarAlerta("Error", "No se encontró la mascota seleccionada.");
        }
    }

    @FXML
    private void onRecogerClick() {
        String cedula = txtCedulaRecoger.getText().trim();
        if (cedula.isEmpty() || cedula.length() != 10) {
            mostrarAlerta("Error", "Ingrese una cédula válida de 10 caracteres.");
            return;
        }

        Persona dueno = centroDeAdopcion.buscarCliente(cedula);
        if (dueno == null) {
            mostrarAlerta("Error", "Cliente no encontrado.");
            return;
        }

        int indiceSeleccionado = lvGuarderia.getSelectionModel().getSelectedIndex();
        if (indiceSeleccionado < 0 || indiceSeleccionado >= centroDeAdopcion.getGuarderia().size()) {
            mostrarAlerta("Error", "Seleccione una mascota de la lista para recoger.");
            return;
        }

        Mascota mascota = centroDeAdopcion.getGuarderia().get(indiceSeleccionado);

        if (mascota.getDueno() != dueno) {
            mostrarAlerta("Error", "Esa mascota no le pertenece al cliente con cédula " + cedula + ".");
            return;
        }

        centroDeAdopcion.recogerMascota(mascota.getNombre(), dueno);
        mostrarInformacion("Guardería", "La mascota " + mascota.getNombre() + " ha sido recuperada exitosamente.");
        cargarGuarderia();
        txtCedulaRecoger.clear();
    }

    @FXML
    private void onCerrarClick() {
        ((Stage) cbDuenos.getScene().getWindow()).close();
    }

    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    private void mostrarInformacion(String titulo, String mensaje) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
