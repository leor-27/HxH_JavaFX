package com.example.agpoon_hxhactivityoop.Controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class BaseController {

    protected void switchScene(ActionEvent event, String fxmlFile) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/agpoon_hxhactivityoop/View/" + fxmlFile));
        Parent root = loader.load();
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }

    public void goToHome(ActionEvent event) throws IOException { switchScene(event, "home-view.fxml"); System.out.println("Home button clicked!"); }
    public void goToEnhancers(ActionEvent event) throws IOException { switchScene(event, "enhancer-view.fxml"); System.out.println("Enhancer button clicked!"); }
    public void goToEmitters(ActionEvent event) throws IOException { switchScene(event, "emitter-view.fxml"); System.out.println("Emitter button clicked!"); }
    public void goToManipulators(ActionEvent event) throws IOException { switchScene(event, "manipulator-view.fxml"); System.out.println("Manipulator button clicked!"); }
    public void goToSpecialists(ActionEvent event) throws IOException { switchScene(event, "specialist-view.fxml"); System.out.println("Specialist button clicked!"); }
    public void goToConjurers(ActionEvent event) throws IOException { switchScene(event, "conjurer-view.fxml"); System.out.println("Conjurer button clicked!"); }
    public void goToTransmuters(ActionEvent event) throws IOException { switchScene(event, "transmuter-view.fxml"); System.out.println("Transmuter button clicked!"); }
}