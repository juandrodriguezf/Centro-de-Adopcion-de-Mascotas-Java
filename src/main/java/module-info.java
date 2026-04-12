/**
 * 
 */
/**
 * 
 */
module Proyecto_JAVA {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;

    opens Paquete to javafx.fxml, javafx.graphics;
    exports Paquete;
}