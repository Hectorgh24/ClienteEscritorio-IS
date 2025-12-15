/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controlescolarfx;

import dominio.CatalogoImp;
import dominio.ProfesorImp;
import dto.Respuesta;
import interfaz.INotificador;
import java.net.URL;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import pojo.Profesor;
import pojo.Rol;
import utilidad.Constantes;
import utilidad.Utilidades;

/**
 * FXML Controller class
 *
 * @author julia
 */
public class FXMLFormularioProfesorController implements Initializable {

    @FXML
    private TextField tfNoPersonal;
    @FXML
    private TextField tfNombre;
    @FXML
    private TextField tfApellidoPaterno;
    @FXML
    private TextField tfApellidoMaterno;
    @FXML
    private DatePicker dpFechaNacimiento;
    @FXML
    private DatePicker dpFechaContratacion;
    @FXML
    private TextField tfContrasenia;
    @FXML
    private ComboBox<Rol> cbRol;
    
    private ObservableList<Rol> roles;
    
    private Profesor profesorEdicion;
    
    private INotificador observador;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
        cargarRolesProfesor();
    } 
    
    @FXML
    private void clicCancelar(ActionEvent event) {
        cerrarVentana();
    }
    
    public void inicializarDatos(Profesor profesorEdicion, INotificador observador) {
        this.profesorEdicion = profesorEdicion;
        this.observador = observador;
        if (profesorEdicion != null) {
            tfNoPersonal.setText(profesorEdicion.getNoPersonal());
            tfNombre.setText(profesorEdicion.getNombre());
            tfApellidoPaterno.setText(profesorEdicion.getApellidoPaterno());
            tfApellidoMaterno.setText(profesorEdicion.getApellidoMaterno());
            dpFechaNacimiento.setValue(LocalDate.parse(profesorEdicion.getFechaNacimiento()));
            dpFechaContratacion.setValue(LocalDate.parse(profesorEdicion.getFechaContratacion()));
            int posicionRol = obtenerPosicionRol(profesorEdicion.getIdRol());
            cbRol.getSelectionModel().select(posicionRol);
            tfNoPersonal.setEditable(false);
            tfContrasenia.setVisible(false);
        }
    }

    @FXML
    private void clicGuardar(ActionEvent event) {
        if (sonCamposValidos()) {
            Profesor profesor = new Profesor();
            profesor.setNombre(tfNombre.getText());
            profesor.setApellidoPaterno(tfApellidoPaterno.getText());
            profesor.setApellidoMaterno(tfApellidoMaterno.getText());
            profesor.setNoPersonal(tfNoPersonal.getText());
            profesor.setPassword(tfContrasenia.getText());
            profesor.setFechaNacimiento(dpFechaNacimiento.getValue().toString());
            profesor.setFechaContratacion(dpFechaContratacion.getValue().toString());
            Rol rolSeleccionado = cbRol.getSelectionModel().getSelectedItem();
            profesor.setIdRol(rolSeleccionado.getIdRol());
            if (profesorEdicion == null) {
                 registrarProfesor(profesor);
            } else {
                editarProfesor(profesor);
            }    
        }
    }
    
    private void cargarRolesProfesor () {
        HashMap<String, Object> respuesta = CatalogoImp.obtenerRolesSistema();
        if (!(boolean) respuesta.get(Constantes.KEY_ERROR)) {
            List<Rol> rolesAPI = (List<Rol>)respuesta.get(Constantes.KEY_LISTA);
            roles = FXCollections.observableArrayList();
            roles.addAll(rolesAPI);
            cbRol.setItems(roles);
        } else {
            Utilidades.mostrarAlertaSimple("ERROR", 
                    respuesta.get(Constantes.KEY_MENSAJE).toString(), 
                    Alert.AlertType.NONE);
        }
    }
    
    private void cerrarVentana() {
        //Stage escenario = (Stage) tfNombre.getScene().getWindow();
        //escenario.close();
        ((Stage) tfNombre.getScene().getWindow()).close();
    }
    
    private boolean sonCamposVacios(){
        return true;
    }
    
    private boolean sonCamposValidos() {
        return true;
    }
    
    private void registrarProfesor(Profesor profesor) {
        Respuesta respuesta = ProfesorImp.registrar(profesor);
        if(!respuesta.isError()) {
            Utilidades.mostrarAlertaSimple("Profesor registrado", respuesta.getMensaje(), Alert.AlertType.INFORMATION);
            observador.notificarOperacionExitosa("registro", profesor.getNombre());
            cerrarVentana();
        } else {
            Utilidades.mostrarAlertaSimple("Eror al registrar", respuesta.getMensaje(), Alert.AlertType.ERROR);
        }
    }
    
    private int obtenerPosicionRol(int idRol) {
        for (int i = 0; i < roles.size(); i++) {
            if(roles.get(i).getIdRol() == idRol) 
                return i;
           
        }
        
        return -1;
    }
    
    private void editarProfesor(Profesor profesor) {
        profesor.setIdProfesor(profesorEdicion.getIdProfesor());
        Respuesta respuesta = ProfesorImp.editar(profesor);
        if(!respuesta.isError()) {
            Utilidades.mostrarAlertaSimple("Profesor registrado", respuesta.getMensaje(), Alert.AlertType.INFORMATION);
            observador.notificarOperacionExitosa("editar", profesor.getNombre());
        } else {
            Utilidades.mostrarAlertaSimple("Eror al registrar", respuesta.getMensaje(), Alert.AlertType.ERROR);
        }
    }

    
}
