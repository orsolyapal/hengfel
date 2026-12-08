/*
* File: HengfelController.java
* Author: Pál Orsolya
* Copyright: 2026, Nagy János
* Group: II-E
* Date: 2026-12-08
* Github: https://github.com/orsolyapal/
* Licenc: MIT
*/
package com.example;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;

public class HengfelController {

    @FXML
    private Button aboutBtn;

    @FXML
    private Button calcBtn;

    @FXML
    private Button exitBtn;

    @FXML
    private TextField heightField;

    @FXML
    private TextField radiusField;

    @FXML
    private TextField surfaceField;

    @FXML
    void onClickAboutBtn(ActionEvent event) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Névjegy");
        alert.setHeaderText("hengfel");
        alert.setContentText("hengfel 1.0\nSzoft II-E\nLicensz: MIT Licensz\n" + 
        "JavaFX\nKészült: 2026-12-08");
        alert.initOwner(App.currentStage);
        alert.showAndWait();
    }

    @FXML
    void onClickCalcBtn(ActionEvent event) {
        String radiusStr = radiusField.getText();
        double radius = Double.parseDouble(radiusStr);

        String heightStr = heightField.getText();
        double height = Double.parseDouble(heightStr);

        double surface = calcCylinderSurface(radius, height);

        surfaceField.setText(String.valueOf(surface));
    }

    @FXML
    void onClickExitBtn(ActionEvent event) {
        Platform.exit();
    }

    private double calcCylinderSurface(double radius, double height){
        return 2*Math.PI*Math.pow(radius,2)+2*Math.PI*radius*height;
    }

}
