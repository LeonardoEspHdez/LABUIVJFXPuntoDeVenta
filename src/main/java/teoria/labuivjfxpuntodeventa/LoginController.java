package teoria.labuivjfxpuntodeventa;


import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author Leonardo
 */
public class LoginController implements Initializable {

    @FXML
    private TextField txtUsuario;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private Label lblError;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {

        txtUsuario.textProperty().addListener((obs, oldVal, newVal) -> lblError.setText(""));
        txtPassword.textProperty().addListener((obs, oldVal, newVal) -> lblError.setText(""));
    }

    @FXML
    private void ingresar() {

        String usuario = txtUsuario.getText();
        String password = txtPassword.getText();

        if (usuario.equals("admin") && password.equals("campusjalpa")) {
            abrirVentanaPrincipal();
        } else {
            lblError.setText("Nombre de Usuario o Contraseña incorrectos");
            lblError.setStyle("-fx-text-fill: red;");
            txtUsuario.requestFocus();
        }
    }

    private void abrirVentanaPrincipal() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("ventanaprincipal-view.fxml"));
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.show();

            // cerrar login
            Stage actual = (Stage) txtUsuario.getScene().getWindow();
            actual.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
