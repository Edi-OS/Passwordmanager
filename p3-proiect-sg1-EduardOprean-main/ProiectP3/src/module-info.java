module ProiectPIPI
{
	requires javafx.controls;
	requires javafx.fxml;
	 requires java.sql;
	 requires java.desktop;
	requires org.apache.commons.text;
	requires org.apache.commons.lang3;
	opens application to javafx.graphics, javafx.fxml;
}