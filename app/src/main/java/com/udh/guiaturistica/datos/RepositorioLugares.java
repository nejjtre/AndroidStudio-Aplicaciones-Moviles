package com.udh.guiaturistica.datos;

import com.udh.guiaturistica.R;
import com.udh.guiaturistica.modelo.LugarItem;

import java.util.ArrayList;
import java.util.List;

public class RepositorioLugares {

    private static final List<LugarItem> listaLugares = new ArrayList<>();

    public static List<LugarItem> getListaLugares() {
        if (listaLugares.isEmpty()) {
            listaLugares.add(new LugarItem("Botanica Food", "Restaurante gastronómico que combina ingredientes locales y cocina fusión en un ambiente acogedor.", "Gastronómico", 12, 23, false, R.drawable.botanicafood));
            listaLugares.add(new LugarItem("Cueva de las Lechuzas", "Espectacular gruta de la cadena montañosa de la Bella Durmiente, habitada por guácharos y murciélagos.", "Cultural", 6, 18, false, R.drawable.cueva_de_las_lechuzas));
            listaLugares.add(new LugarItem("El Bambú", "Reconocido restaurante campestre y turístico especializado en platos típicos de la región de Huánuco.", "Gastronómico", 11, 22, false, R.drawable.elbambu));
            listaLugares.add(new LugarItem("Kotosh - Templo de las Manos Cruzadas", "Sitio arqueológico y uno de los centros ceremoniales más antiguos de América y del Perú.", "Cultural", 8, 17, false, R.drawable.kotosh));
            listaLugares.add(new LugarItem("Puente Calicanto", "Histórico puente sobre el río Huallaga construido a base de piedra canto rodado, cal y clara de huevo.", "Turístico", 0, 24, true, R.drawable.puente_calicanto));
            listaLugares.add(new LugarItem("Trapiche", "Tradicional espacio gastronómico para disfrutar de la mejor sazón regional, bebidas típicas y parrillas.", "Gastronómico", 11, 23, false, R.drawable.trapiche));
        }
        return listaLugares;
    }

    public static void agregarLugar(LugarItem lugar) {
        getListaLugares().add(lugar);
    }

    public static void actualizarLugar(int posicion, LugarItem lugar) {
        if (posicion >= 0 && posicion < getListaLugares().size()) {
            getListaLugares().set(posicion, lugar);
        }
    }

    public static void eliminarLugar(int posicion) {
        if (posicion >= 0 && posicion < getListaLugares().size()) {
            getListaLugares().remove(posicion);
        }
    }
}
