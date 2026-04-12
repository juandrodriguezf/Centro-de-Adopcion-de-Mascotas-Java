package Paquete;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Button;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

public class CambiarNombreController {

    @FXML private ComboBox<String> cbDuenos;
    @FXML private Label lblDueno;
    @FXML private ComboBox<String> cbMascotas;
    @FXML private TextField txtNuevoNombre;
    @FXML private Button btnCambiar;

    private CentroAdopcion centroDeAdopcion;
    private Persona duenoActual;
    private Mascota mascotaSeleccionada;

    public void setCentroAdopcion(CentroAdopcion centro) {
        this.centroDeAdopcion = centro;
        cargarDuenos();

        cbDuenos.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null && !newVal.startsWith("(")) {
                String cedula = extraerCedula(newVal);
                duenoActual = centroDeAdopcion.buscarCliente(cedula);
                if (duenoActual != null) {
                    lblDueno.setText("Dueño: " + duenoActual.getNombre());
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
        cbMascotas.getItems().clear();
        if (duenoActual == null || duenoActual.getMascotas().isEmpty()) {
            cbMascotas.getItems().add("(Sin mascotas registradas)");
            cbMascotas.setDisable(true);
            txtNuevoNombre.setDisable(true);
            btnCambiar.setDisable(true);
        } else {
            for (Mascota m : duenoActual.getMascotas()) {
                cbMascotas.getItems().add(m.getNombre() + " - " + m.getClass().getSimpleName());
            }
            cbMascotas.setDisable(false);

            cbMascotas.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
                if (newVal != null && !newVal.startsWith("(")) {
                    txtNuevoNombre.setDisable(false);
                    seleccionarMascota(newVal);
                } else {
                    txtNuevoNombre.setDisable(true);
                    btnCambiar.setDisable(true);
                }
            });
        }
    }

    private void seleccionarMascota(String texto) {
        String nombreMascota = texto.split(" - ")[0];
        mascotaSeleccionada = duenoActual.buscarMascota(nombreMascota);
        btnCambiar.setDisable(mascotaSeleccionada == null);
    }

    @FXML
    private void onCambiarClick() {
        String nuevoNombre = txtNuevoNombre.getText().trim();
        if (nuevoNombre.isEmpty()) {
            mostrarAlerta("Error", "El nuevo nombre no puede estar vacío.");
            return;
        }

        if (mascotaSeleccionada == null) {
            mostrarAlerta("Error", "Seleccione una mascota primero.");
            return;
        }

        String nombreAnterior = mascotaSeleccionada.getNombre();
        duenoActual.cambiarNombreMascota(mascotaSeleccionada, nuevoNombre);

        mostrarInformacion("Nombre Cambiado",
                "La mascota '" + nombreAnterior + "' ahora se llama '" + nuevoNombre + "'.");

        ((Stage) txtNuevoNombre.getScene().getWindow()).close();
    }

    @FXML
    private void onCancelarClick() {
        ((Stage) txtNuevoNombre.getScene().getWindow()).close();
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
