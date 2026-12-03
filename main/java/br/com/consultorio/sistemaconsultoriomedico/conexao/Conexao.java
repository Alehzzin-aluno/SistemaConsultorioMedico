package br.com.consultorio.sistemaconsultoriomedico.conexao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    private static final String URL =
            "jdbc:mysql://localhost:3306/consultoriomedico";

    private static final String USUARIO = "root";

    private static final String SENHA = "";

    public static Connection conectar() {

        try {
            Connection conexao = DriverManager.getConnection(
                    URL, USUARIO, SENHA
            );

            System.out.println("Conexão realizada com sucesso!");

            return conexao;

        } catch (SQLException erro) {

            System.out.println("Erro ao conectar ao banco de dados:");
            erro.printStackTrace();

            return null;
        }
    }
}
