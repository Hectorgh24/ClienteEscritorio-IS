/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dominio;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import conexion.ConexionAPI;
import dto.Respuesta;
import java.net.HttpURLConnection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import pojo.Profesor;
import pojo.RespuestaHTTP;
import utilidad.Constantes;
import java.lang.reflect.Type;
import java.net.URLEncoder;


/**
 *
 * @author julia
 */
public class ProfesorImp {
    //Tres errores posibles: URL, Datos, Vacia o No
    // El HashMap es una colección que es clave valor, en donde el valor solo acepta un tipo, por lo tanto una solución es Objeto, el cual es el padre de de padres, el jefe de jefes
    public static HashMap<String, Object> obtenerTodos() {
        HashMap<String, Object> respuesta = new LinkedHashMap<>();
        String URL = Constantes.URL_WS + "profesor/obtener-todos";
        RespuestaHTTP respuestaAPI = ConexionAPI.peticionGET(URL);
        if (respuestaAPI.getCodigo() == HttpURLConnection.HTTP_OK) {
            Gson gson = new Gson();
            Type tipoLista = new TypeToken<List<Profesor>>(){}.getType();
            List<Profesor> profesores = gson.fromJson(respuestaAPI.getContenido(), tipoLista);
            respuesta.put("error", false);
            respuesta.put("profesores", profesores);
        } else {
            respuesta.put("error", true);
            switch(respuestaAPI.getCodigo()){
                   case Constantes.ERROR_MALFORMED_URL:
                       respuesta.put("mensaje",(String.valueOf(Constantes.ERROR_MALFORMED_URL)));
                       break;
                       
                   case Constantes.ERROR_SOLICITUD:
                       respuesta.put("mensaje",(String.valueOf(Constantes.MSJ_ERROR_PETICION)));
                       break;
                   default:
                       respuesta.put("mensaje",("Lo sentimos, hay problemas para verificar sus credenciales en este momento, por favor intentelo más tarde."));
               }
        }
        
        return respuesta;
    }
    
    public static Respuesta registrar(Profesor profesor) {
        Respuesta respuesta = new Respuesta();
        String URL = Constantes.URL_WS + "profesor/registrar";
        Gson gson = new Gson();
        Respuesta respuestaNoPersonal = comprobarNoPersonal(profesor);
        if (!respuestaNoPersonal.isError()) {
            String parametrosJSON = gson.toJson(profesor);
            RespuestaHTTP respuestaAPI = ConexionAPI.peticionBody(URL, 
                    Constantes.PETICION_POST, parametrosJSON, Constantes.APPLICATION_JSON);
            if (respuestaAPI.getCodigo() == HttpURLConnection.HTTP_OK) {
                respuesta = gson.fromJson(respuestaAPI.getContenido(), Respuesta.class);
            } else {
                respuesta.setError(true);
                switch(respuestaAPI.getCodigo()){
                       case Constantes.ERROR_MALFORMED_URL:

                           respuesta.setMensaje(String.valueOf(Constantes.MSJ_ERROR_PETICION));
                           break;

                       case Constantes.ERROR_SOLICITUD:
                           respuesta.setMensaje((String.valueOf(Constantes.MSJ_ERROR_PETICION)));
                           break;
                       default:
                           respuesta.setMensaje("Lo sentimos, hay problemas para verificar sus credenciales en este momento, por favor intentelo más tarde.");
                }

            }
        } else {
            respuesta.setError(true);
            respuesta.setMensaje(respuestaNoPersonal.getMensaje());
        }
        
        
        return respuesta;
    }
    
    public static Respuesta comprobarNoPersonal(Profesor profesor) {
        Respuesta respuesta = new Respuesta();
        Gson gson = new Gson();
        String URL = Constantes.URL_WS + "profesor/noPersonal";

        try {
            // Preparar parámetro tipo formulario
            String parametros = "noPersonal=" + URLEncoder.encode(profesor.getNoPersonal().toUpperCase(), "UTF-8");


            // Petición HTTP tipo x-www-form-urlencoded
            RespuestaHTTP respuestaAPI = ConexionAPI.peticionBody(
                URL,
                Constantes.PETICION_POST,
                parametros,
                "application/x-www-form-urlencoded"
            );

            if (respuestaAPI.getCodigo() == HttpURLConnection.HTTP_OK) {
                respuesta = gson.fromJson(respuestaAPI.getContenido(), Respuesta.class);
            } else {
                respuesta.setError(true);
                respuesta.setMensaje("Error al comprobar el noPersonal.");
            }

        } catch (Exception e) {
            respuesta.setError(true);
            respuesta.setMensaje("Error: " + e.getMessage());
        }

        return respuesta;
    }

    public static Respuesta editar(Profesor profesor) {
        Respuesta respuesta = new Respuesta();
        String URL = Constantes.URL_WS + "profesor/editar";
        Gson gson = new Gson();
        String parametrosJSON = gson.toJson(profesor);
        RespuestaHTTP respuestaAPI = ConexionAPI.peticionBody(URL, "PUT", parametrosJSON, Constantes.APPLICATION_JSON);
        
        if (respuestaAPI.getCodigo() == HttpURLConnection.HTTP_OK) {
            respuesta = gson.fromJson(respuestaAPI.getContenido(), Respuesta.class);
        } else {
            respuesta.setError(true);
                switch(respuestaAPI.getCodigo()){
                       case Constantes.ERROR_MALFORMED_URL:

                           respuesta.setMensaje(String.valueOf(Constantes.MSJ_ERROR_PETICION));
                           break;

                       case Constantes.ERROR_SOLICITUD:
                           respuesta.setMensaje((String.valueOf(Constantes.MSJ_ERROR_PETICION)));
                           break;
                       default:
                           respuesta.setMensaje("Lo sentimos, hay problemas para editar la información en este momento, por favor intentelo más tarde.");
                }
        }
        
        return respuesta;       
        
    }
    
    public static Respuesta eliminar(int idProfesor) {
        Respuesta respuesta = new Respuesta();
        Gson gson = new Gson();
        String URL = Constantes.URL_WS + "profesor/eliminar/" + idProfesor;
        RespuestaHTTP respuestaAPI = ConexionAPI.peticionSinBody(URL, Constantes.PETICION_DELETE);
        if (respuestaAPI.getCodigo() == HttpURLConnection.HTTP_OK) {
            respuesta = gson.fromJson(respuestaAPI.getContenido(), Respuesta.class);
        } else {
            respuesta.setError(true);
                switch(respuestaAPI.getCodigo()){
                       case Constantes.ERROR_MALFORMED_URL:

                           respuesta.setMensaje(String.valueOf(Constantes.MSJ_ERROR_PETICION));
                           break;

                       case Constantes.ERROR_SOLICITUD:
                           respuesta.setMensaje((String.valueOf(Constantes.MSJ_ERROR_PETICION)));
                           break;
                       default:
                           respuesta.setMensaje("Lo sentimos, hay problemas para eliminar la información en este momento, por favor intentelo más tarde.");
                }   
        }
        
        return respuesta;

    }
}
