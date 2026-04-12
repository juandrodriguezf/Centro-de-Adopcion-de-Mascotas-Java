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

    @FXML private ComboBox<String> cbDuenos;
    @FXML private Label lblCliente;
    @FXML private ListView<Mascota> lvMascotas;
    @FXML private Button btnAdoptar;

    private CentroAdopcion centroDeAdopcion;
    private Persona clienteActual;

    public void setCentroAdopcion(CentroAdopcion centro) {
        this.centroDeAdopcion = centro;
        cargarDuenos();
        cargarMascotasDisponibles();

        cbDuenos.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                String cedula = extraerCedula(newVal);
                clienteActual = centroDeAdopcion.buscarCliente(cedula);
                if (clienteActual != null) {
                    lblCliente.setText("Cliente: " + clienteActual.getNombre());
                    btnAdoptar.setDisable(false);
                }
            }
        });
    }

    private void cargarDuenos() {
        cbDuenos.getItems().clear();
        if (centroDeAdopcion.getClientes().isEmpty()) {
            cbDuenos.getItems().add("(No hay clientes registrados)");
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

    private void cargarMascotasDisponibles() {
        lvMascotas.getItems().clear();
        for (Mascota m : centroDeAdopcion.getInternos()) {
            if (m.calcularEdad() > 1) {
                lvMascotas.getItems().add(m);
            }
        }
    }

    @FXML
    private void onNuevoClienteClick() {
        registrarNuevoCliente("");
    }

    private void registrarNuevoCliente(String cedulaPredeterminada) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("persona.fxml"));
            Parent root = loader.load();
            
            PersonaController controller = loader.getController();
            if (!cedulaPredeterminada.isEmpty()) {
                controller.setCedula(cedulaPredeterminada);
            }
            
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
                cargarDuenos();
                cbDuenos.getSelectionModel().select(clienteActual.getNombre() + " (" + clienteActual.getCedula() + ")");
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
            ((Stage) cbDuenos.getScene().getWindow()).close();
        }
    }

    @FXML
    private void onCancelarClick() {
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
