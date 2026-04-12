package Paquete;

import javafx.fxml.FXML;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.stage.Stage;

import java.util.ArrayList;

public class VerAdopcionesController {

    @FXML private TableView<Persona> tablaClientes;
    @FXML private TableColumn<Persona, String> colNombreDueno;
    @FXML private TableColumn<Persona, String> colCedula;
    @FXML private TableColumn<Persona, String> colResidencia;
    @FXML private TableColumn<Persona, Integer> colEdadDueno;
    @FXML private TableColumn<Persona, Integer> colMascotasAdoptadas;

    @FXML private TableView<Mascota> tablaMascotasAdoptadas;
    @FXML private TableColumn<Mascota, String> colNombreMascota;
    @FXML private TableColumn<Mascota, String> colTipoMascota;
    @FXML private TableColumn<Mascota, String> colRazaMascota;
    @FXML private TableColumn<Mascota, Float> colPesoMascota;
    @FXML private TableColumn<Mascota, Integer> colEdadMascota;

    private CentroAdopcion centroDeAdopcion;

    public void setCentroAdopcion(CentroAdopcion centro) {
        this.centroDeAdopcion = centro;
        configurarTablas();
        cargarClientes();
    }

    private void configurarTablas() {
        // Tabla clientes
        colNombreDueno.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colCedula.setCellValueFactory(new PropertyValueFactory<>("cedula"));
        colResidencia.setCellValueFactory(new PropertyValueFactory<>("residencia"));
        colEdadDueno.setCellValueFactory(new PropertyValueFactory<>("edad"));
        colMascotasAdoptadas.setCellValueFactory(new PropertyValueFactory<>("mascotas"));

        // Tabla mascotas adoptadas
        colNombreMascota.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colTipoMascota.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colRazaMascota.setCellValueFactory(new PropertyValueFactory<>("raza"));
        colPesoMascota.setCellValueFactory(new PropertyValueFactory<>("peso"));
        colEdadMascota.setCellValueFactory(new PropertyValueFactory<>("edad"));

        // Al seleccionar un cliente, mostrar sus mascotas
        tablaClientes.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                cargarMascotasDelCliente(newVal);
            }
        });
    }

    private void cargarClientes() {
        ObservableList<Persona> listaClientes = FXCollections.observableArrayList(centroDeAdopcion.getClientes());
        tablaClientes.setItems(listaClientes);
    }

    private void cargarMascotasDelCliente(Persona cliente) {
        ObservableList<Mascota> listaMascotas = FXCollections.observableArrayList(cliente.getMascotas());
        tablaMascotasAdoptadas.setItems(listaMascotas);
    }

    @FXML
    private void onCerrarClick() {
        ((Stage) tablaClientes.getScene().getWindow()).close();
    }
}
