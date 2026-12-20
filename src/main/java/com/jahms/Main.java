package com.jahms;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import javafx.scene.Scene;
import com.jahms.services.MemberService;

public class Main extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/main.fxml"));

        Scene scene = new Scene(loader.load(), 1200, 750);
        scene.getStylesheets().add(getClass().getResource("/css/style.css").toExternalForm());

        stage.setTitle("JAHMS - v.1");
        stage.setMinWidth(500);
        stage.setMinHeight(800);
        stage.setScene(scene);
        stage.show();

        MemberService memberService = new MemberService();
        memberService.addMember("User1", "Test Entry");
        System.out.println(memberService.getMembers());
    }
    public static void main(String[] args) {
        launch(args);
    }
}
