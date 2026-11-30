package com.udh.guiaturistica.negocio;

import com.udh.guiaturistica.modelo.ResenaItem;
import java.util.List;
import java.util.Locale;

public class ResenaService {

    public String validarResena(String usuario, float calificacion, String comentario,
                                List<ResenaItem> resenasExistentes, boolean esEdicion, int idActual) {

        if (calificacion <= 0 || calificacion > 5) {
            return "Debe seleccionar entre 1 y 5 estrellas.";
        }
        if (usuario == null || usuario.trim().length() < 3) {
            return "El nombre debe tener al menos 3 caracteres.";
        }
        if (comentario == null || comentario.trim().length() < 5) {
            return "La reseña debe tener al menos 5 caracteres.";
        }

        if (resenasExistentes != null) {
            for (ResenaItem r : resenasExistentes) {
                if (r.getUsuario().equalsIgnoreCase(usuario.trim())) {
                    if (!esEdicion || r.getId() != idActual) {
                        return "Este usuario ya publicó una reseña aquí. Edite la existente.";
                    }
                }
            }
        }

        return null;
    }

    public String obtenerResumenCalificacion(List<ResenaItem> resenas) {
        if (resenas == null || resenas.isEmpty()) {
            return "Sin calificaciones aún";
        }
        float suma = 0;
        for (ResenaItem r : resenas) {
            suma += r.getCalificacion();
        }
        float promedio = suma / resenas.size();
        String estado;

        if (promedio >= 4.5f) {
            estado = "Destino Top";
        } else if (promedio >= 3.5f) {
            estado = "Recomendado";
        } else {
            estado = "Regular";
        }

        return String.format(Locale.US, "Promedio: %.1f ★ (%d reseñas) - %s", promedio, resenas.size(), estado);
    }
}
