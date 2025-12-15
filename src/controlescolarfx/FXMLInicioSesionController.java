/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controlescolarfx;

import conexion.ConexionAPI;
import dominio.InicioSesionImp;
import dto.RSAutenticacionAdmin;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import pojo.Profesor;
import pojo.RespuestaHTTP;
import utilidad.Constantes;
import utilidad.Utilidades;

/**
 * FXML Controller class
 *
 * @author julia
 */
public class FXMLInicioSesionController implements Initializable {

    @FXML
    private Button btnIngresar;
    @FXML
    private TextField tfNumeroPersonal;
    @FXML
    private PasswordField pfContrasenia;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
    @FXML
    private void clicIniciarSesion(ActionEvent event) {
        /*System.out.println("Correo: " + tfCorreo.getText());
        System.out.println("Contraseña: " + tpcontrasenia.getText());*/
        /*String correo = tfNumeroPersonal.getText();
        String password = pfContrasenia.getText();
        
        if(!correo.isEmpty() && !password.isEmpty()) {
            //irPantallaInicio();
            //TEMPORAL
            String parametros = "noPersonal="+tfNumeroPersonal.getText() +"&password="+pfContrasenia.getText();
            String URL = Constantes.URL_WS + "autenticacion/administracion";
            RespuestaHTTP resp = ConexionAPI.peticionBody(URL, "POST", parametros, "application/x-www-form-urlencoded");
            
            System.out.println("Codigo respuesta: " + resp.getCodigo());
            if (resp.getCodigo() == 200) {
                System.out.println("Contenido WS: " + resp.getContenido());
            }
            
        } else {
            Alert alerta = new Alert(Alert.AlertType.WARNING);
            alerta.setTitle("Campos vacíos");
            //alerta.setHeaderText("Falta información");
            alerta.setContentText("Debes ingresar tu correo electrónico y tu contraseña para iniciar sesión");
            alerta.show(); //show solo es para permitir cambiar el foco, showandwait solo hasta quee presiones aceptar se perderá el foco
        }*/
        
        String noPersonal = tfNumeroPersonal.getText();
        String password = pfContrasenia.getText();
        
         if(!noPersonal.isEmpty() && !password.isEmpty()) {
            verificarCredenciales(noPersonal, password);
         
        } else {
            Utilidades.mostrarAlertaSimple("Campos requeridos",
                    "Ingrese todos los datos requeridos",
                 Alert.AlertType.WARNING);
        } 
    }
    
    private void verificarCredenciales(String noPersonal, String password){
        RSAutenticacionAdmin respuesta = InicioSesionImp.verificarCredenciales(noPersonal, password);
        
        if(!respuesta.isError()){
            Utilidades.mostrarAlertaSimple("Credenciales verificadas",
                    "Bienvenido(a) profesor (a) " +respuesta.profesor.getNombre() +
                            " al sistema de control escolar",
                    Alert.AlertType.INFORMATION);
            irPantallaInicio(respuesta.getProfesor());
        }else{
            Utilidades.mostrarAlertaSimple("Error", respuesta.getMensaje(), Alert.AlertType.ERROR);
        }
    }

    
    /*private void irPantallaInicio(){
        try {
            //Crear la Scena - Escena
            //Stage -> Scena -> Parent -> FXML
            Parent vista = FXMLLoader.load(getClass().getResource("FXMLPrincipal.fxml"));
            Scene escenaPrincipal = new Scene(vista);
            
            // Obtener escenario actual
            Stage stPrincipal = (Stage) tfNumeroPersonal.getScene().getWindow();
            // Cammbio de escena
            stPrincipal.setScene(escenaPrincipal);
            stPrincipal.setTitle("Inicio");
            stPrincipal.show();
            
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }*/
    
    private void irPantallaInicio(Profesor profesor){
        try {
        FXMLLoader cargador = new FXMLLoader(getClass().getResource("FXMLPrincipal.fxml"));
            Parent vista = cargador.load();
            //Crear la Scena - Escena
            //Stage -> Scena -> Parent -> FXML
           //acceder al controlador
           FXMLPrincipalController controlador = cargador.getController();
           controlador.cargarInformacion(profesor);
            Scene escenaPrincipal = new Scene(vista);
            
            // Obtener escenario actual
            Stage stPrincipal = (Stage) tfNumeroPersonal.getScene().getWindow();
            // Cammbio de escena
            stPrincipal.setScene(escenaPrincipal);
            stPrincipal.setTitle("Inicio");
            stPrincipal.show();
            
        } catch (IOException ex) {
            ex.printStackTrace();
        }

    }
}
