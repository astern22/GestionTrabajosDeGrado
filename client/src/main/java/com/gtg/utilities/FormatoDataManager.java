package com.gtg.utilities;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class FormatoDataManager {

    // Instancia Singleton
    private static FormatoDataManager instance;

    // Campos
    private String objetivoGeneral = "";
    private String objetivosEspecificos = "";

    private String formatoPath = "";
    private String formatoNombre = "";

    private String cartaPath = "";
    private String cartaNombre = "";

    // ===========================
    // Constructores
    // ===========================

    // Constructor vacío (para el Singleton)
    private FormatoDataManager() {}

    // Constructor adicional para crear instancias con path
    public FormatoDataManager(String formatoPath) {
        this.formatoPath = formatoPath;
    }

    // Obtener instancia única (Singleton)
    public static FormatoDataManager getInstance() {
        if (instance == null) {
            instance = new FormatoDataManager();
        }
        return instance;
    }

    // Resetear valores
    public void limpiar() {
        objetivoGeneral = "";
        objetivosEspecificos = "";
        formatoPath = "";
        formatoNombre = "";
        cartaPath = "";
        cartaNombre = "";
    }
}
