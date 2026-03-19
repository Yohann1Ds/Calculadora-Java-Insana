import javax.swing.*;
import java.awt.*;

public class Calculadora {

  private JFrame janela;
  private JTextField visorEquacao;
  private JTextField visorAtual;

  public Calculadora() {
    janela = new JFrame();

    janela.setTitle("Calculadora Sem Herança");
    janela.setSize(350, 450);
    janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    janela.setLayout(new BorderLayout(10, 10));

    JPanel painelVisores = new JPanel(new GridLayout(2, 1));
    visorEquacao = new JTextField();
    visorEquacao.setEditable(false);
    visorEquacao.setHorizontalAlignment(JTextField.RIGHT);

    visorAtual = new JTextField("0");
    visorAtual.setEditable(false);
    visorAtual.setFont(new Font("Arial", Font.BOLD, 28));
    visorAtual.setHorizontalAlignment(JTextField.RIGHT);

    painelVisores.add(visorEquacao);
    painelVisores.add(visorAtual);

    janela.add(painelVisores, BorderLayout.NORTH);

    JPanel painelBotoes = new JPanel(new GridLayout(4, 4, 5, 5));
    String[] textos = {
        "7", "8", "9", "/",
        "4", "5", "6", "*",
        "1", "2", "3", "-",
        "0", "C", "=", "+"
    };

    for (String texto : textos) {
      JButton btn = new JButton(texto);
      btn.addActionListener(null);
      painelBotoes.add(btn);
    }

    janela.add(painelBotoes, BorderLayout.CENTER);

    janela.setVisible(true);
  }
}