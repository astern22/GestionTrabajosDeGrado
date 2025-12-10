module org.example.client {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.net.http;
    requires org.json;
    requires static lombok;
    requires java.desktop;
    requires javafx.graphics;
    requires javafx.base;
    //requires org.example.client;


    // 🔹 Exportar y abrir paquetes
    opens com.gtg.main to javafx.fxml;
    exports com.gtg.main;

    exports com.gtg.controllers;
    opens com.gtg.controllers to javafx.fxml;

    // ✅ IMPORTANTE: permitir reflexión a las entidades para PropertyValueFactory
    opens com.gtg.entities to javafx.base;
}
