
package br.com.consultorio.sistemaconsultoriomedico;

import br.com.consultorio.sistemaconsultoriomedico.conexao.Conexao;
import java.sql.Connection;

public class TesteConexao {

    public static void main(String[] args) {

        Connection conexao = Conexao.conectar();

        if (conexao != null) {
            System.out.println("Banco de dados conectado!");
            
            try {
                conexao.close();
                System.out.println("Conexão encerrada.");
            } catch (Exception erro) {
                erro.printStackTrace();
            }

        } else {
            System.out.println("Não foi possível conectar ao banco.");
        }
    }
}
