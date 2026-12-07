import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

/*
 * Trabalho Final (Substitui PII) - Tela de cadastro de aluno de academia.
 * Campos: Nome (String), Idade (int), Peso (float), Altura (float), Objetivo (String).
 * Botoes: Incluir (registra no banco de dados, sem consistencia), Limpar,
 * Apresenta Dados (mostra os dados da tela em formato json em um JOptionPane) e Sair.
 * Nome: Igor Flores
 */

public class FormAcademia extends JFrame {

    private static final String URL = "jdbc:sqlserver://localhost:1433;databaseName=academia;encrypt=false;trustServerCertificate=true";
    private static final String USUARIO = "sa";
    private static final String SENHA = "Tp04@Aulajava";

    private JTextField txtNome = new JTextField();
    private JTextField txtIdade = new JTextField();
    private JTextField txtPeso = new JTextField();
    private JTextField txtAltura = new JTextField();
    private JTextField txtObjetivo = new JTextField();

    public FormAcademia() {
        setTitle("Cadastro de Aluno - Academia");
        setSize(420, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel campos = new JPanel(new GridLayout(5, 2, 10, 10));
        campos.add(new JLabel("Nome:"));
        campos.add(txtNome);
        campos.add(new JLabel("Idade:"));
        campos.add(txtIdade);
        campos.add(new JLabel("Peso (kg):"));
        campos.add(txtPeso);
        campos.add(new JLabel("Altura (m):"));
        campos.add(txtAltura);
        campos.add(new JLabel("Objetivo:"));
        campos.add(txtObjetivo);
        campos.setBorder(BorderFactory.createEmptyBorder(15, 15, 0, 15));

        JPanel botoes = new JPanel(new GridLayout(1, 4));
        JButton btnIncluir = new JButton("Incluir");
        JButton btnLimpar = new JButton("Limpar");
        JButton btnApresenta = new JButton("Apresenta Dados");
        JButton btnSair = new JButton("Sair");
        botoes.add(btnIncluir);
        botoes.add(btnLimpar);
        botoes.add(btnApresenta);
        botoes.add(btnSair);

        add(campos, BorderLayout.CENTER);
        add(botoes, BorderLayout.SOUTH);

        btnIncluir.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                incluir();
            }
        });

        btnLimpar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                txtNome.setText("");
                txtIdade.setText("");
                txtPeso.setText("");
                txtAltura.setText("");
                txtObjetivo.setText("");
            }
        });

        btnApresenta.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                apresentar();
            }
        });

        btnSair.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void incluir() {
        String sql = "INSERT INTO tbalunos (nome, idade, peso, altura, objetivo) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(URL, USUARIO, SENHA);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, txtNome.getText());
            ps.setInt(2, Integer.parseInt(txtIdade.getText().trim()));
            ps.setFloat(3, lerFloat(txtPeso.getText()));
            ps.setFloat(4, lerFloat(txtAltura.getText()));
            ps.setString(5, txtObjetivo.getText());
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Aluno incluido com sucesso!");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Idade, peso e altura devem ser numericos.");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao incluir: " + ex.getMessage());
        }
    }

    private void apresentar() {
        try {
            String json = paraJson(txtNome.getText(),
                    Integer.parseInt(txtIdade.getText().trim()),
                    lerFloat(txtPeso.getText()),
                    lerFloat(txtAltura.getText()),
                    txtObjetivo.getText());
            JOptionPane.showMessageDialog(this, json);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Idade, peso e altura devem ser numericos.");
        }
    }

    private static float lerFloat(String texto) {
        return Float.parseFloat(texto.trim().replace(",", "."));
    }

    static String paraJson(String nome, int idade, float peso, float altura, String objetivo) {
        return "{\n"
             + "  \"nome\": \"" + escapar(nome) + "\",\n"
             + "  \"idade\": " + idade + ",\n"
             + "  \"peso\": " + peso + ",\n"
             + "  \"altura\": " + altura + ",\n"
             + "  \"objetivo\": \"" + escapar(objetivo) + "\"\n"
             + "}";
    }

    private static String escapar(String s) {
        return s.replace("\\", "\\\\").replace("\"", "\\\"")
                .replace("\n", "\\n").replace("\r", "\\r").replace("\t", "\\t");
    }

    public static void main(String[] args) {
        new FormAcademia();
    }
}
