package vista;

import entidades.Cliente;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class ControladorCalculadora {

    @FXML
    private TextField txtN1;

    @FXML
    private TextField txtN2;

    @FXML
    private Label lblSalida;

    private final Cliente cliente = new Cliente();

    private static final String IP_SERVIDOR = "localhost";
    private static final int PUERTO_SERVIDOR = 5000;

    @FXML
    private void sumar() {
        operar("+");
    }

    @FXML
    private void restar() {
        operar("-");
    }

    @FXML
    private void multiplicar() {
        operar("*");
    }

    @FXML
    private void dividir() {
        operar("/");
    }

    private void operar(String operacion) {
        try {
            double n1 = Double.parseDouble(txtN1.getText().trim());
            double n2 = Double.parseDouble(txtN2.getText().trim());

            if (operacion.equals("/") && n2 == 0) {
                mostrarError("No se puede dividir para cero");
                return;
            }

            String respuesta = cliente.enviar(IP_SERVIDOR, PUERTO_SERVIDOR, n1, n2, operacion);
            lblSalida.setText(respuesta);

        } catch (NumberFormatException e) {
            mostrarError("Ingrese solo números válidos");
        } catch (Exception e) {
            mostrarError("Error al comunicarse con el servidor");
            e.printStackTrace();
        }
    }

    private void limpiarCampos() {
        txtN1.clear();
        txtN2.clear();
    }
    private void mostrarError(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText("Atención");
        alert.setContentText("\n" + mensaje + "\n");
        alert.showAndWait();
    }
}