/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controlescolarfx;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.embed.swing.SwingFXUtils;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import javax.imageio.ImageIO;
import utilidad.Utilidades;

/**
 * FXML Controller class
 *
 * @author julia
 */
public class FXMLFotoProfesorController implements Initializable {

    @FXML
    private ImageView ivFotoProfesor;
    private File foto;
    private int idProfesor;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
    public void inicializarValores(int idProfesor) {
        this.idProfesor = idProfesor;
    }
    //Crearlo, configurarlo, mostrarlo un filechooser
    private void msotrarDialogoSleccion() {
        FileChooser dialogo = new FileChooser();
        dialogo.setTitle("Selecciona una foto");
        //ExtensionFilter está dentro de la clase FileChooser, es una clase como cualquiera, pero debe pasar por su clase contenedora, incluso se pueden definir intefaces,
        //finalmente funciona como un contenedor la clase principal, no es herencia, cualquier cambio en filechooser afecta extensionfilter
        FileChooser.ExtensionFilter filtroImg = new FileChooser.ExtensionFilter("Archivo de Imagen (.jpg, .png)", "*.jpg", "*.png");
        dialogo.getExtensionFilters().add(filtroImg);
        foto = dialogo.showOpenDialog(ivFotoProfesor.getScene().getWindow()); //No necesita casteo  
        if (foto != null) {
            mostrarFoto(foto);
        }
    }
    
    private void mostrarFoto(File file) {
        try {
            BufferedImage bufferImp = ImageIO.read(file);
            Image imagen = SwingFXUtils.toFXImage(bufferImp, null);
            ivFotoProfesor.setImage(imagen);
        } catch (IOException e) {
            Utilidades.mostrarAlertaSimple("Error", "Error al cargar la foto", Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void clicSeleccionarFoto(ActionEvent event) {
       msotrarDialogoSleccion();
    }

    @FXML
    private void clicGuardarFoto(ActionEvent event) {
    }
    
}
