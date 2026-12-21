package com.jahms.controllers;

import com.jahms.models.Member;
import com.jahms.services.MemberService;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.beans.property.SimpleStringProperty;

import java.time.LocalDate;


public class MemberController {

    @FXML
    private TableView<Member> registryTable;
    @FXML
    private TableColumn<Member, String> notesColumn;
    @FXML
    private TableColumn<Member, String> idColumn;
    @FXML
    private TableColumn<Member, String> registeredColumn;
    @FXML
    private TableColumn<Member, String> nameColumn;
    @FXML
    private TableColumn<Member, String> dateColumn;

    @FXML
    private void initialize() {
        notesColumn.setCellValueFactory(entry ->
                new SimpleStringProperty(entry.getValue().notes()));
        nameColumn.setCellValueFactory(entry ->
                new SimpleStringProperty(entry.getValue().name()));
        idColumn.setCellValueFactory(entry ->
                new SimpleStringProperty(entry.getValue().memberKey()));
        dateColumn.setCellValueFactory(entry ->
                new SimpleStringProperty(entry.getValue().joinedOn().toString()));
        registeredColumn.setCellValueFactory(entry->
                new SimpleStringProperty(entry.getValue().lastRegistered() == null
                        ? "N/A"
                        : entry.getValue().lastRegistered().toString()));
    }
}
