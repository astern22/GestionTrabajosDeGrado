package com.gtg.utilities;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class FormatoDataManager {

    //  Instancia Singleton
    private static FormatoDataManager instance;

    //  Campos
    private String objetivoGeneral = "";
    private String objetivosEspecificos = "";

    private String formatoPath = "";
    private String formatoNombre = "";

    private String cartaPath = "";
    private String cartaNombre = "";

    // Constructor privado (patrón Singleton)
    private FormatoDataManager() {}

    //  Obtener instancia única
    public static FormatoDataManager getInstance() {
        if (instance == null) {
            instance = new FormatoDataManager();
        }
        return instance;
    }

    //  Resetear todos los valores
    public void limpiar() {
        objetivoGeneral = "";
        objetivosEspecificos = "";
        formatoPath = "";
        formatoNombre = "";
        cartaPath = "";
        cartaNombre = "";
    }
}
