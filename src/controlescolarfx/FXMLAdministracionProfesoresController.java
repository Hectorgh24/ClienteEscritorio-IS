/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controlescolarfx;

import dominio.ProfesorImp;
import dto.Respuesta;
import interfaz.INotificador;
import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;
import pojo.Profesor;
import utilidad.Utilidades;

/**
 * FXML Controller class
 *
 * @author julia
 */
public class FXMLAdministracionProfesoresController implements Initializable, INotificador  {

    @FXML
    private TextField tfBusqueda;
    @FXML
    private TableView<Profesor> tvProfesores;
    @FXML
    private TableColumn colNoPersonal;
    @FXML
    private TableColumn colNombre;
    @FXML
    private TableColumn colApPaterno;
    @FXML
    private TableColumn colApMaterno;
    @FXML
    private TableColumn colFechaContratacion;
    @FXML
    private TableColumn colRol;
    
    private ObservableList<Profesor> profesores;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
        configurarTabla();
        cargarInformacionProfesores();
    } 
    
    private void configurarTabla () {
        colNoPersonal.setCellValueFactory(new PropertyValueFactory("noPersonal"));
        colNombre.setCellValueFactory(new PropertyValueFactory("nombre"));
        colApPaterno.setCellValueFactory(new PropertyValueFactory("apellidoPaterno"));
        colApMaterno.setCellValueFactory(new PropertyValueFactory("apellidoMaterno"));
        colFechaContratacion.setCellValueFactory(new PropertyValueFactory("fechaContratacion"));
        colRol.setCellValueFactory(new PropertyValueFactory("rol"));
    }
    
    private void cargarInformacionProfesores() {
        HashMap<String, Object> respuesta = ProfesorImp.obtenerTodos();
        boolean esError = (boolean) respuesta.get("error");
        if (!esError) {
            List<Profesor> profesoresAPI = (List<Profesor>) respuesta.get("profesores");
            //ObservableList,tiene esteroides, lista que tiene un patron de diseñó observador, es un chismoso que está al pendeunte de algo y se le notifica a alguien, a quien lo creo
            //Cada que hay un cambio en una lista, el cambio se ve reflejado en la tabla
            profesores = FXCollections.observableArrayList();
            profesores.addAll(profesoresAPI);
            tvProfesores.setItems(profesores);
        } else {
            Utilidades.mostrarAlertaSimple("Error al cargar", "" + respuesta.get("mensaje"), Alert.AlertType.NONE);
        }
    }

    @FXML
    private void clicRegistrar(ActionEvent event) {
        irFormulario(null);
    }

    @FXML
    private void ClicEditar(ActionEvent event) {
        Profesor profesor = tvProfesores.getSelectionModel().getSelectedItem();
        if (profesor != null) {
            irFormulario(profesor);
        } else {
            Utilidades.mostrarAlertaSimple("Selecciona profesor", "Para editar la información de un profesor, debes seleccionarlo", Alert.AlertType.WARNING);
        }
    }

    @FXML
    private void eliminar(ActionEvent event) {
        Profesor profesor = tvProfesores.getSelectionModel().getSelectedItem();
        if (profesor != null) {
            boolean confirmarOperacion = Utilidades.mostrarAlertaConfirmacion("Eliminar profesor", 
                    "¿Estás seguro de eliminar el registro del profesor(a): "
                            + profesor.getNombre() + " " + profesor.getApellidoPaterno() + " " + profesor.getApellidoPaterno() + "?\nAl eliminar un registro no podrás recuperar la inforamación");
            if (confirmarOperacion){
                eliminarProfesor(profesor.getIdProfesor());
            }
        } else {
             Utilidades.mostrarAlertaSimple("Selecciona profesor", "Para eliminar la información de un profesor, debes seleccionarlo", Alert.AlertType.WARNING);
        }
    }
    
    private void eliminarProfesor(int idProfesor) {
        Respuesta respuesta = ProfesorImp.eliminar(idProfesor);
        if(!respuesta.isError()) {
            Utilidades.mostrarAlertaSimple("Registro eliminado",
                    "El registro del profesor(a) fue eliminado correctamente", Alert.AlertType.INFORMATION);
            cargarInformacionProfesores();
        } else {
            Utilidades.mostrarAlertaSimple("Error al eliminar", respuesta.getMensaje(), Alert.AlertType.ERROR);
        }
    }
    
    private void irFormulario(Profesor profesor) {
        FXMLLoader cargador = new FXMLLoader(getClass().getResource("FXMLFormularioProfesor.fxml"));
        try {
            Parent vista = cargador.load();
            FXMLFormularioProfesorController controlador = cargador.getController();
            controlador.inicializarDatos(profesor, this);
            Scene escena = new Scene(vista);
            Stage escenario = new Stage();
            escenario.setScene(escena);
            escenario.setTitle("Formulario Profesor");
            escenario.initModality(Modality.APPLICATION_MODAL);
            escenario.showAndWait();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
    
    private void irSeleccionarFoto(Profesor profesor) {
        FXMLLoader cargador = new FXMLLoader(getClass().getResource("FXMLFotoProfesor.fxml"));
        try {
            Parent vista = cargador.load();
            FXMLFotoProfesorController controlador = cargador.getController();
            controlador.inicializarValores(profesor.getIdProfesor());
            Scene escena = new Scene(vista);
            Stage escenario = new Stage();
            escenario.setScene(escena);
            escenario.setTitle("Selección de foto profesor");
            escenario.initModality(Modality.APPLICATION_MODAL);
            escenario.showAndWait();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    @Override
    public void notificarOperacionExitosa(String operacion, String nombre) {
        System.out.print("Operación: " + operacion + "nombre profesor: " + nombre);
        cargarInformacionProfesores();
    }

    @FXML
    private void clicFoto(ActionEvent event) {
        Profesor profesor = tvProfesores.getSelectionModel().getSelectedItem();
        if (profesor != null) {
            irSeleccionarFoto(profesor);
        } else {
            Utilidades.mostrarAlertaSimple("Selecciona profesor", "Para seleccionar la foto de un profesor, debes seleccionar al profesor", Alert.AlertType.WARNING);
        }
    }
    
}
