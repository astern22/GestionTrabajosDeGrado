package com.gtg.repository;

import org.json.JSONObject;
import java.util.Optional;

public interface IFormatoRepository {
    Optional<String> enviarFormato(JSONObject formatoJson);
}
