package com.beautymanager.dao;

import com.beautymanager.entidade.Cliente;
import java.util.List;

public interface DAO {

    public void adicionar(Cliente a);

    public List<Cliente> pesquisarTodos();
}
