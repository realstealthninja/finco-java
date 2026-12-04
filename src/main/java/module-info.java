module site.stealthy.finco {
	requires java.sql;
	requires java.xml;

	requires javafx.controls;
    requires javafx.fxml;
    requires transitive javafx.graphics;
    
    requires com.zaxxer.hikari;
	
    requires org.slf4j;
	requires java.desktop;
	requires javafx.base;
	

    opens site.stealthy.finco to javafx.fxml;
    opens site.stealthy.finco.controllers to javafx.fxml;
    
    exports site.stealthy.finco.controllers;
    exports site.stealthy.finco;
}
