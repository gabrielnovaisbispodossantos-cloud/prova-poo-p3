package com.beautymanager.fronteira;

import com.beautymanager.controle.Control;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.beans.binding.Bindings;
import javafx.util.converter.NumberStringConverter;

public class Boundary extends Application {

    private Control control = new Control();

    private TextField txtId = new TextField();
    private TextField txtNome = new TextField();
    private TextField txtCpf = new TextField();
    private TextField txtTelefone = new TextField();
    private TextField txtEmail = new TextField();
    private TextField txtEndereco = new TextField();
    private TextField txtNascimento = new TextField();

    @Override
    public void start(Stage stage) {

        GridPane grid = new GridPane();
        grid.setHgap(8);
        grid.setVgap(8);

        txtId.setEditable(false);

        grid.add(new Label("ID:"), 0, 0);
        grid.add(new Label("Nome:"), 0, 1);
        grid.add(new Label("CPF:"), 0, 2);
        grid.add(new Label("Telefone:"), 0, 3);
        grid.add(new Label("E-mail:"), 0, 4);
        grid.add(new Label("Endereço:"), 0, 5);
        grid.add(new Label("Nascimento:"), 0, 6);

        grid.add(txtId, 1, 0);
        grid.add(txtNome, 1, 1);
        grid.add(txtCpf, 1, 2);
        grid.add(txtTelefone, 1, 3);
        grid.add(txtEmail, 1, 4);
        grid.add(txtEndereco, 1, 5);
        grid.add(txtNascimento, 1, 6);

        generateBindings();

        Scene scene = new Scene(grid, 600, 400);
        stage.setScene(scene);
        stage.setTitle("Cadastro de Clientes");
        stage.show();
    }

    public void generateBindings() {

        Bindings.bindBidirectional(
            txtId.textProperty(),
            control.idProperty(),
            new NumberStringConverter()
        );

        Bindings.bindBidirectional(txtNome.textProperty(), control.nomeProperty());
        Bindings.bindBidirectional(txtCpf.textProperty(), control.cpfProperty());
        Bindings.bindBidirectional(txtTelefone.textProperty(), control.telefoneProperty());
        Bindings.bindBidirectional(txtEmail.textProperty(), control.emailProperty());
        Bindings.bindBidirectional(txtEndereco.textProperty(), control.enderecoProperty());
        Bindings.bindBidirectional(txtNascimento.textProperty(), control.dataNascimentoProperty());
    }

    public static void main(String[] args) {
        Application.launch(Boundary.class, args);
    }
}
