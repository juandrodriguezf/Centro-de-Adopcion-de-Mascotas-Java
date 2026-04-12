package Paquete;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.DatePicker;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.util.Calendar;
import java.util.GregorianCalendar;

public class RescatarController {

    @FXML private TextField txtNombre;
    @FXML private TextField txtRaza;
    @FXML private TextField txtPeso;
    @FXML private DatePicker dpNacimiento;
    @FXML private ComboBox<String> cbTipo;

    private Mascota mascotaRescatada;

    public Mascota getMascotaRescatada() {
        return mascotaRescatada;
    }

    @FXML
    private void onGuardarClick() {
        if (validarCampos()) {
            try {
                String nombre = txtNombre.getText();
                String raza = txtRaza.getText();
                float peso = Float.parseFloat(txtPeso.getText());
                LocalDate fecha = dpNacimiento.getValue();
                Calendar nacimiento = new GregorianCalendar(fecha.getYear(), fecha.getMonthValue() - 1, fecha.getDayOfMonth());
                
                String tipo = cbTipo.getValue();
                if ("Perro".equals(tipo)) {
                    mascotaRescatada = new Perro(raza, nacimiento, peso, nombre, false);
                } else {
                    mascotaRescatada = new Gato(raza, nacimiento, peso, nombre, true);
                }

                // Cerrar ventana
                ((Stage) txtNombre.getScene().getWindow()).close();

            } catch (NumberFormatException e) {
                mostrarAlerta("Error", "El peso debe ser un número válido.");
            }
        }
    }

    @FXML
    private void onCancelarClick() {
        mascotaRescatada = null;
        ((Stage) txtNombre.getScene().getWindow()).close();
    }

    private boolean validarCampos() {
        if (txtNombre.getText().isEmpty() || txtRaza.getText().isEmpty() || 
            txtPeso.getText().isEmpty() || dpNacimiento.getValue() == null || 
            cbTipo.getValue() == null) {
            mostrarAlerta("Campos incompletos", "Por favor llene todos los campos.");
            return false;
        }
        return true;
    }

    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
