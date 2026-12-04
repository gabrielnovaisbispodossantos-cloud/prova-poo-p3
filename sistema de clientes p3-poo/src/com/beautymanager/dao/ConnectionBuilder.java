package com.beautymanager.dao;

import java.sql.Connection;
import java.sql.SQLException;

public class ConnectionBuilder {

    public static Connection getConnection() throws SQLException {
        return Conexao.conectar();
    }
}
