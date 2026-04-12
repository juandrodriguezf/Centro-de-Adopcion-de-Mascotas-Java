package Paquete;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Button;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

public class CambiarNombreController {

    @FXML private TextField txtCedula;
    @FXML private Label lblDueno;
    @FXML private ComboBox<String> cbMascotas;
    @FXML private TextField txtNuevoNombre;
    @FXML private Button btnCambiar;

    private CentroAdopcion centroDeAdopcion;
    private Persona duenoActual;
    private Mascota mascotaSeleccionada;

    public void setCentroAdopcion(CentroAdopcion centro) {
        this.centroDeAdopcion = centro;
    }

    @FXML
    private void onBuscarDuenoClick() {
        String cedula = txtCedula.getText().trim();
        if (cedula.isEmpty() || cedula.length() != 10) {
            mostrarAlerta("Error", "Ingrese una cédula válida de 10 caracteres.");
            return;
        }

        duenoActual = centroDeAdopcion.buscarCliente(cedula);

        if (duenoActual == null) {
            mostrarAlerta("Error", "Cliente no encontrado. Registre al cliente primero desde la opción de Adoptar.");
            lblDueno.setText("Dueño: No encontrado");
            cbMascotas.setDisable(true);
            cbMascotas.getItems().clear();
            txtNuevoNombre.setDisable(true);
            btnCambiar.setDisable(true);
            return;
        }

        lblDueno.setText("Dueño: " + duenoActual.getNombre());

        // Cargar mascotas del dueño
        cbMascotas.getItems().clear();
        if (duenoActual.getMascotas().isEmpty()) {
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

        ((Stage) txtCedula.getScene().getWindow()).close();
    }

    @FXML
    private void onCancelarClick() {
        ((Stage) txtCedula.getScene().getWindow()).close();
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
