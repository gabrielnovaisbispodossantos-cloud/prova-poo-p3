package com.beautymanager.fronteira;

import com.beautymanager.controle.Control;
import com.beautymanager.entidade.Cliente;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.beans.binding.Bindings;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.util.converter.NumberStringConverter;

public class Boundary extends Application {

    private Control control = new Control();

    // Campos do formulário
    private TextField txtId = new TextField();
    private TextField txtNome = new TextField();
    private TextField txtCpf = new TextField();
    private TextField txtTelefone = new TextField();
    private TextField txtEmail = new TextField();
    private TextField txtEndereco = new TextField();
    private TextField txtNascimento = new TextField();

    // Botões
    private Button btnAdicionar = new Button("Adicionar");
    private Button btnPesquisar = new Button("Pesquisar");

    // Tabela e colunas
    private TableView<Cliente> tabela = new TableView<>();

    private TableColumn<Cliente, String> colId = new TableColumn<>("ID");
    private TableColumn<Cliente, String> colNome = new TableColumn<>("Nome");
    private TableColumn<Cliente, String> colCpf = new TableColumn<>("CPF");
    private TableColumn<Cliente, String> colTelefone = new TableColumn<>("Telefone");
    private TableColumn<Cliente, String> colEmail = new TableColumn<>("E-mail");
    private TableColumn<Cliente, String> colEndereco = new TableColumn<>("Endereço");
    private TableColumn<Cliente, String> colNascimento = new TableColumn<>("Nascimento");

    @Override
    public void start(Stage stage) {

        BorderPane panPrincipal = new BorderPane();
        GridPane grid = new GridPane();

        grid.setHgap(8);
        grid.setVgap(8);

        Scene scene = new Scene(panPrincipal, 950, 550);
        stage.setScene(scene);
        stage.setTitle("Cadastro de Clientes");

        // Campos do formulário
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

        grid.add(btnAdicionar, 0, 7);
        grid.add(btnPesquisar, 1, 7);

        // Configuração das colunas da tabela
        colId.setCellValueFactory(
            item -> new ReadOnlyStringWrapper(
                String.valueOf(item.getValue().getId())
            )
        );

        colNome.setCellValueFactory(
            item -> new ReadOnlyStringWrapper(item.getValue().getNome())
        );

        colCpf.setCellValueFactory(
            item -> new ReadOnlyStringWrapper(item.getValue().getCpf())
        );

        colTelefone.setCellValueFactory(
            item -> new ReadOnlyStringWrapper(item.getValue().getTelefone())
        );

        colEmail.setCellValueFactory(
            item -> new ReadOnlyStringWrapper(item.getValue().getEmail())
        );

        colEndereco.setCellValueFactory(
            item -> new ReadOnlyStringWrapper(item.getValue().getEndereco())
        );

        colNascimento.setCellValueFactory(
            item -> new ReadOnlyStringWrapper(item.getValue().getDataNascimento())
        );

        tabela.getColumns().addAll(
            colId,
            colNome,
            colCpf,
            colTelefone,
            colEmail,
            colEndereco,
            colNascimento
        );

        tabela.setItems(control.listaProperty().get());
        control.pesquisar();

        // Vinculação dos campos às propriedades do Control
        generateBindings();

        // Eventos dos botões
        btnAdicionar.setOnAction(e -> control.adicionar());
        btnPesquisar.setOnAction(e -> control.pesquisar());

        // Organização da tela
        panPrincipal.setTop(grid);
        panPrincipal.setCenter(tabela);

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
