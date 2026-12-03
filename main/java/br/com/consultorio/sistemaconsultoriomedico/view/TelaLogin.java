
package br.com.consultorio.sistemaconsultoriomedico.view;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import br.com.consultorio.sistemaconsultoriomedico.util.BotaoArredondado;

public class TelaLogin extends JFrame {

    public TelaLogin() {
        configurarTela();
    }

    // Método para criar o campo de texto
    private JTextField criarCampoTexto() {

        JTextField campo = new JTextField();

        campo.setFont(new Font("Arial", Font.PLAIN, 14));
        campo.setPreferredSize(new Dimension(280, 42));
        campo.setMaximumSize(new Dimension(280, 42));

        campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(210, 220, 230), 1
                ),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));

        return campo;
    }

    // Método para criar o campo de senha
    private JPasswordField criarCampoSenha() {

        JPasswordField campo = new JPasswordField();

        campo.setFont(new Font("Arial", Font.PLAIN, 14));
        campo.setPreferredSize(new Dimension(280, 42));
        campo.setMaximumSize(new Dimension(280, 42));

        campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(210, 220, 230), 1
                ),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));

        return campo;
    }

    // Configuração principal da tela
    private void configurarTela() {

        setTitle("Sistema de Consultório Médico");
        setSize(900, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Painel principal
        JPanel painelPrincipal = new JPanel(new GridLayout(1, 2));
        painelPrincipal.setBackground(Color.WHITE);

        // Painel azul esquerdo
        JPanel painelAzul = new JPanel();

        painelAzul.setBackground(new Color(18, 59, 112));
        painelAzul.setLayout(
                new BoxLayout(painelAzul, BoxLayout.Y_AXIS)
        );
        painelAzul.setBorder(
                new EmptyBorder(100, 40, 100, 40)
        );

        JLabel tituloSistema = new JLabel("Consultório Médico");
        tituloSistema.setForeground(Color.WHITE);
        tituloSistema.setFont(
                new Font("Arial", Font.BOLD, 28)
        );

        JLabel subtitulo = new JLabel(
                "Cuidado, saúde e confiança."
        );
        subtitulo.setForeground(new Color(200, 225, 245));
        subtitulo.setFont(
                new Font("Arial", Font.PLAIN, 15)
        );

        painelAzul.add(tituloSistema);
        painelAzul.add(Box.createVerticalStrut(20));
        painelAzul.add(subtitulo);

        // Painel branco direito
        JPanel painelLogin = new JPanel();

        painelLogin.setBackground(Color.WHITE);
        painelLogin.setLayout(
                new BoxLayout(painelLogin, BoxLayout.Y_AXIS)
        );
        painelLogin.setBorder(
                new EmptyBorder(80, 55, 80, 55)
        );

        // Título
        JLabel tituloLogin = new JLabel("Bem-vindo de volta!");
        tituloLogin.setFont(
                new Font("Arial", Font.BOLD, 26)
        );
        tituloLogin.setForeground(new Color(18, 59, 112));

        // Subtítulo
        JLabel subtituloLogin = new JLabel(
                "Entre com seus dados para continuar."
        );
        subtituloLogin.setFont(
                new Font("Arial", Font.PLAIN, 13)
        );
        subtituloLogin.setForeground(Color.GRAY);

        // Campo usuário
        JLabel labelUsuario = new JLabel("Usuário");
        JTextField campoUsuario = criarCampoTexto();

        // Campo senha
        JLabel labelSenha = new JLabel("Senha");
        JPasswordField campoSenha = criarCampoSenha();

        // Botão personalizado
        BotaoArredondado botaoEntrar =
                new BotaoArredondado("ENTRAR");

        botaoEntrar.setMaximumSize(
                new Dimension(280, 42)
        );

        botaoEntrar.setPreferredSize(
                new Dimension(280, 42)
        );

        // Adicionando os componentes
        painelLogin.add(tituloLogin);
        painelLogin.add(Box.createVerticalStrut(10));
        painelLogin.add(subtituloLogin);
        painelLogin.add(Box.createVerticalStrut(40));

        painelLogin.add(labelUsuario);
        painelLogin.add(Box.createVerticalStrut(8));
        painelLogin.add(campoUsuario);
        painelLogin.add(Box.createVerticalStrut(25));

        painelLogin.add(labelSenha);
        painelLogin.add(Box.createVerticalStrut(8));
        painelLogin.add(campoSenha);
        painelLogin.add(Box.createVerticalStrut(35));

        painelLogin.add(botaoEntrar);

        // Adicionando os painéis à janela
        painelPrincipal.add(painelAzul);
        painelPrincipal.add(painelLogin);

        add(painelPrincipal);
    }
}
