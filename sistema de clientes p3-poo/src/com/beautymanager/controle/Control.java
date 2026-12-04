package com.beautymanager.controle;

import com.beautymanager.dao.DAO;
import com.beautymanager.dao.DAOImplementation;
import com.beautymanager.entidade.Cliente;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Control {

    private DAO dao;

    private IntegerProperty id = new SimpleIntegerProperty(0);
    private StringProperty nome = new SimpleStringProperty("");
    private StringProperty cpf = new SimpleStringProperty("");
    private StringProperty telefone = new SimpleStringProperty("");
    private StringProperty email = new SimpleStringProperty("");
    private StringProperty endereco = new SimpleStringProperty("");
    private StringProperty dataNascimento = new SimpleStringProperty("");

    private ObjectProperty<ObservableList<Cliente>> lista =
            new SimpleObjectProperty<>(FXCollections.observableArrayList());

    public Control() {
        dao = new DAOImplementation();
    }

    public IntegerProperty idProperty() {
        return id;
    }

    public StringProperty nomeProperty() {
        return nome;
    }

    public StringProperty cpfProperty() {
        return cpf;
    }

    public StringProperty telefoneProperty() {
        return telefone;
    }

    public StringProperty emailProperty() {
        return email;
    }

    public StringProperty enderecoProperty() {
        return endereco;
    }

    public StringProperty dataNascimentoProperty() {
        return dataNascimento;
    }

    public ObjectProperty<ObservableList<Cliente>> listaProperty() {
        return lista;
    }

    public void adicionar() {

        Cliente cliente = new Cliente();

        cliente.setNome(nome.get());
        cliente.setCpf(cpf.get());
        cliente.setTelefone(telefone.get());
        cliente.setEmail(email.get());
        cliente.setEndereco(endereco.get());
        cliente.setDataNascimento(dataNascimento.get());

        dao.adicionar(cliente);
        pesquisar();
        limparCampos();
    }

    public void pesquisar() {
        lista.get().clear();
        lista.get().addAll(dao.pesquisarTodos());
    }

    public void limparCampos() {
        id.set(0);
        nome.set("");
        cpf.set("");
        telefone.set("");
        email.set("");
        endereco.set("");
        dataNascimento.set("");
    }
}
