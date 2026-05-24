import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class CalculadoraFrame extends JFrame {

    private JTextField txtNumero1;
    private JTextField txtNumero2;
    private JTextField txtResultado;

    private JButton btnSumar;
    private JButton btnRestar;
    private JButton btnMultiplicar;
    private JButton btnDividir;

    private HistorialDAO dao;

    public CalculadoraFrame() {

        dao = new HistorialDAO();

        setTitle("Calculadora Oracle");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        iniciarComponentes();
    }

    private void iniciarComponentes() {

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 2, 10, 10));

        panel.add(new JLabel("Número 1:"));
        txtNumero1 = new JTextField();
        panel.add(txtNumero1);

        panel.add(new JLabel("Número 2:"));
        txtNumero2 = new JTextField();
        panel.add(txtNumero2);

        panel.add(new JLabel("Resultado:"));
        txtResultado = new JTextField();
        txtResultado.setEditable(false);
        panel.add(txtResultado);

        btnSumar = new JButton("Sumar");
        btnRestar = new JButton("Restar");
        btnMultiplicar = new JButton("Multiplicar");
        btnDividir = new JButton("Dividir");

        panel.add(btnSumar);
        panel.add(btnRestar);
        panel.add(btnMultiplicar);
        panel.add(btnDividir);

        add(panel);

        btnSumar.addActionListener(this::sumar);
        btnRestar.addActionListener(this::restar);
        btnMultiplicar.addActionListener(this::multiplicar);
        btnDividir.addActionListener(this::dividir);
    }

    private void sumar(ActionEvent e) {

        calcular("SUMA");
    }

    private void restar(ActionEvent e) {

        calcular("RESTA");
    }

    private void multiplicar(ActionEvent e) {

        calcular("MULTIPLICACION");
    }

    private void dividir(ActionEvent e) {

        calcular("DIVISION");
    }

    private void calcular(String operacion) {

        try {

            double n1 =
                    Double.parseDouble(txtNumero1.getText());

            double n2 =
                    Double.parseDouble(txtNumero2.getText());

            double resultado = 0;

            switch (operacion) {

                case "SUMA":
                    resultado = n1 + n2;
                    break;

                case "RESTA":
                    resultado = n1 - n2;
                    break;

                case "MULTIPLICACION":
                    resultado = n1 * n2;
                    break;

                case "DIVISION":

                    if (n2 == 0) {

                        JOptionPane.showMessageDialog(
                                this,
                                "No se puede dividir por cero"
                        );
                        return;
                    }

                    resultado = n1 / n2;
                    break;
            }

            txtResultado.setText(String.valueOf(resultado));

            dao.guardarOperacion(
                    n1,
                    n2,
                    operacion,
                    resultado
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Ingrese valores válidos"
            );
        }
    }
}