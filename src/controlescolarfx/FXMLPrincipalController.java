/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controlescolarfx;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Modality;
import javafx.stage.Stage;
import pojo.Profesor;

/**
 * FXML Controller class
 *
 * @author julia
 */
public class FXMLPrincipalController implements Initializable {

    @FXML
    private Label lbRol;
    @FXML
    private Button btnCerrarSesion;
    @FXML
    private Label lbNombreUsuario;
    @FXML
    private Label lbNumPersonal;
    
    private Profesor profesorSesion;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }

    public void cargarInformacion(Profesor profesor) {
        profesorSesion = profesor;
        lbNombreUsuario.setText(profesor.getNombre() + " " + profesor.getApellidoPaterno() + " " + profesor.getApellidoMaterno());
        lbNumPersonal.setText("No. de Personal: " + profesor.getNoPersonal());
        lbRol.setText("Rol: " + profesor.getRol());
        System.out.println("=== DATOS DEL PROFESOR ===");
        System.out.println("Nombre: " + profesor.getNombre());
        System.out.println("No. Personal: " + profesor.getNoPersonal());
        System.out.println("Rol: " + profesor.getRol());

    }

    @FXML
    private void clickCerrarSesion(ActionEvent event) {
        try {
        Parent vista = FXMLLoader.load(getClass().getResource("FXMLInicioSesion.fxml"));
        Scene escenaPrincipal = new Scene(vista);

        // Obtener la ventana actual desde el botón que disparó el evento
        Stage stPrincipal = (Stage) ((Button) event.getSource()).getScene().getWindow();

        // Cambiar la escena
        stPrincipal.setScene(escenaPrincipal);
        stPrincipal.setTitle("Inicio");
        stPrincipal.show();
    } catch (IOException ex) {
        Logger.getLogger(FXMLPrincipalController.class.getName()).log(Level.SEVERE, null, ex);
    }

    }

    @FXML
    private void clicAdminProfesores(ActionEvent event) {
        try {
            Parent vista = FXMLLoader.load(getClass().getResource("FXMLAdministracionProfesores.fxml"));
            Scene scAdminUsuarios = new Scene(vista);
            
            //generar un nuevo stage
            Stage stAdmin = new Stage();
            stAdmin.setScene(scAdminUsuarios);
            stAdmin.setTitle("Administración de profesores");
            stAdmin.initModality(Modality.APPLICATION_MODAL);
            stAdmin.showAndWait();
        } catch (IOException ex) {
           ex.printStackTrace();
        }
    }
    
}
