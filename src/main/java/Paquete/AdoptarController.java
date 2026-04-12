package Paquete;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;

public class AdoptarController {

    @FXML private TextField txtCedula;
    @FXML private Label lblCliente;
    @FXML private ListView<Mascota> lvMascotas;
    @FXML private Button btnAdoptar;

    private CentroAdopcion centroDeAdopcion;
    private Persona clienteActual;

    public void setCentroAdopcion(CentroAdopcion centro) {
        this.centroDeAdopcion = centro;
        cargarMascotasDisponibles();
    }

    private void cargarMascotasDisponibles() {
        lvMascotas.getItems().clear();
        for (Mascota m : centroDeAdopcion.getInternos()) {
            if (m.calcularEdad() > 1) {
                lvMascotas.getItems().add(m);
            }
        }
    }

    @FXML
    private void onVerificarClick() {
        String cedula = txtCedula.getText();
        if (cedula.isEmpty() || cedula.length() != 10) {
            mostrarAlerta("Error", "Ingrese una cédula válida de 10 caracteres.");
            return;
        }

        clienteActual = centroDeAdopcion.buscarCliente(cedula);

        if (clienteActual == null) {
            System.out.println("Cliente no encontrado, abriendo registro...");
            registrarNuevoCliente(cedula);
        } else {
            lblCliente.setText("Cliente: " + clienteActual.getNombre());
            btnAdoptar.setDisable(false);
        }
    }

    private void registrarNuevoCliente(String cedula) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("persona.fxml"));
            Parent root = loader.load();
            
            PersonaController controller = loader.getController();
            controller.setCedula(cedula);
            
            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle("Registrar Nuevo Cliente");
            stage.setScene(new Scene(root));
            stage.showAndWait();
            
            clienteActual = controller.getNuevaPersona();
            if (clienteActual != null) {
                centroDeAdopcion.agregarCliente(clienteActual);
                lblCliente.setText("Cliente: " + clienteActual.getNombre());
                btnAdoptar.setDisable(false);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void onAdoptarClick() {
        Mascota seleccionada = lvMascotas.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mostrarAlerta("Error", "Por favor seleccione una mascota de la lista.");
            return;
        }

        if (clienteActual != null) {
            centroDeAdopcion.darEnAdopcion(seleccionada, clienteActual);
            mostrarInformacion("Adopción Exitosa", "La mascota " + seleccionada.getNombre() + " ha sido adoptada por " + clienteActual.getNombre());
            ((Stage) txtCedula.getScene().getWindow()).close();
        }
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
