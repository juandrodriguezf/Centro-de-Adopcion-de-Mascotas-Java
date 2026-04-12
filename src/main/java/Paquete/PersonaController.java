package Paquete;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

public class PersonaController {

    @FXML private TextField txtNombre;
    @FXML private TextField txtEdad;
    @FXML private TextField txtResidencia;
    @FXML private TextField txtCedula;

    private Persona nuevaPersona;

    public Persona getNuevaPersona() {
        return nuevaPersona;
    }

    public void setCedula(String cedula) {
        txtCedula.setText(cedula);
    }

    @FXML
    private void onGuardarClick() {
        if (validarCampos()) {
            try {
                String nombre = txtNombre.getText();
                int edad = Integer.parseInt(txtEdad.getText());
                String residencia = txtResidencia.getText();
                String cedula = txtCedula.getText();

                if (cedula.length() != 10) {
                    mostrarAlerta("Error", "La cédula debe tener 10 caracteres.");
                    return;
                }

                nuevaPersona = new Persona(nombre, edad, residencia, cedula);
                ((Stage) txtNombre.getScene().getWindow()).close();

            } catch (NumberFormatException e) {
                mostrarAlerta("Error", "La edad debe ser un número válido.");
            }
        }
    }

    @FXML
    private void onCancelarClick() {
        nuevaPersona = null;
        ((Stage) txtNombre.getScene().getWindow()).close();
    }

    private boolean validarCampos() {
        if (txtNombre.getText().isEmpty() || txtEdad.getText().isEmpty() || 
            txtResidencia.getText().isEmpty() || txtCedula.getText().isEmpty()) {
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
