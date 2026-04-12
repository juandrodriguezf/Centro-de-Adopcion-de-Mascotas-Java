package Paquete;

import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.GregorianCalendar;

public class InteractuarController {

    @FXML private ComboBox<String> cbOrigen;
    @FXML private ListView<String> lvMascotas;
    @FXML private Label lblMascotaInfo;
    @FXML private VBox panelBotones;
    @FXML private TextArea txtResultado;

    private CentroAdopcion centroDeAdopcion;
    private Mascota mascotaSeleccionada;

    public void setCentroAdopcion(CentroAdopcion centro) {
        this.centroDeAdopcion = centro;
        cbOrigen.getItems().addAll("Mascotas Internas", "Mascotas en Guardería");
        cbOrigen.getSelectionModel().selectFirst();
        cargarMascotas();

        cbOrigen.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            cargarMascotas();
        });
    }

    private void cargarMascotas() {
        lvMascotas.getItems().clear();
        lblMascotaInfo.setText("Información: Seleccione una mascota");
        panelBotones.getChildren().clear();
        panelBotones.getChildren().add(new Label("Seleccione una mascota para ver las opciones"));
        txtResultado.clear();
        mascotaSeleccionada = null;

        ArrayList<Mascota> lista = obtenerListaSeleccionada();
        if (lista != null && !lista.isEmpty()) {
            for (Mascota m : lista) {
                String duenoInfo = (m.getDueno() != null) ? " (Dueño: " + m.getDueno().getNombre() + ")" : "";
                lvMascotas.getItems().add(m.getNombre() + " - " + m.getClass().getSimpleName() + duenoInfo);
            }
        } else {
            lvMascotas.getItems().add("(No hay mascotas disponibles)");
        }

        lvMascotas.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null && !newVal.startsWith("(")) {
                seleccionarMascota(newVal);
            }
        });
    }

    private ArrayList<Mascota> obtenerListaSeleccionada() {
        String origen = cbOrigen.getSelectionModel().getSelectedItem();
        if ("Mascotas Internas".equals(origen)) {
            return centroDeAdopcion.getInternos();
        } else if ("Mascotas en Guardería".equals(origen)) {
            return centroDeAdopcion.getGuarderia();
        }
        return null;
    }

    private void seleccionarMascota(String texto) {
        String nombreMascota = texto.split(" - ")[0];
        ArrayList<Mascota> lista = obtenerListaSeleccionada();
        mascotaSeleccionada = centroDeAdopcion.buscarMascota(nombreMascota, lista);

        if (mascotaSeleccionada != null) {
            lblMascotaInfo.setText("Información: " + mascotaSeleccionada.toString());
            mostrarBotonesInteraccion();
        }
    }

    private void mostrarBotonesInteraccion() {
        panelBotones.getChildren().clear();

        if (mascotaSeleccionada instanceof Perro) {
            crearBoton("Tirar la pelota", 1);
            crearBoton("Salir al parque", 2);
            crearBoton("Jugar con otros perros", 3);
            crearBoton("Bañar", 4);
        } else if (mascotaSeleccionada instanceof Gato) {
            crearBoton("Afilar uñas", 1);
            crearBoton("Acariciar", 2);
            crearBoton("Cortar uñas", 3);
        }
    }

    private void crearBoton(String texto, int opcion) {
        Button btn = new Button(texto);
        btn.setPrefWidth(250);
        btn.setOnAction(e -> ejecutarInteraccion(opcion, texto));
        panelBotones.getChildren().add(btn);
    }

    private void ejecutarInteraccion(int opcion, String accion) {
        if (mascotaSeleccionada == null) return;

        mascotaSeleccionada.jugar(opcion);
        centroDeAdopcion.setGanancias(centroDeAdopcion.getGanancias() + 10);

        String resultado = "Mascota: " + mascotaSeleccionada.getNombre() + "\n"
                + "Acción: " + accion + "\n"
                + "Ganancias acumuladas: $" + centroDeAdopcion.getGanancias();

        if (mascotaSeleccionada instanceof Perro) {
            Perro perro = (Perro) mascotaSeleccionada;
            resultado += "\nEstado: " + (perro.isLimpio() ? "Limpio" : "Sucio");
        } else if (mascotaSeleccionada instanceof Gato) {
            Gato gato = (Gato) mascotaSeleccionada;
            resultado += "\nUñas: " + (gato.isUniasLargas() ? "Largas" : "Cortas");
        }

        txtResultado.setText(resultado);
    }

    @FXML
    private void onCerrarClick() {
        ((Stage) cbOrigen.getScene().getWindow()).close();
    }
}
