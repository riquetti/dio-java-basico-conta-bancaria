module org.luis.contabancariabasica {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.luis.contabancariabasica to javafx.fxml;
    exports org.luis.contabancariabasica;
}