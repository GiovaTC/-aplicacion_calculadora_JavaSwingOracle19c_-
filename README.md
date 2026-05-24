# -aplicacion_calculadora_JavaSwingOracle19c_- :.
Aplicación Calculadora Java + Swing + Oracle 19c:

<img width="643" height="361" alt="image" src="https://github.com/user-attachments/assets/c9961c4f-1473-45bb-afa5-8ab43dc6b1dd" />    

<img width="2545" height="1078" alt="image" src="https://github.com/user-attachments/assets/fb78601f-aee5-4f30-a275-1b4caeea263a" />    

```
Descripcion
Desarrollaremos una aplicacion de escritorio en Java que permita:

Realizar operaciones matemáticas
Mostrar interfaz gráfica con Swing
Guardar historial de cálculos en Oracle 19c
Consultar operaciones realizadas
Utilizar JDBC

Tecnologias Utilizadas:
Java 21
Swing
JDBC
Oracle Database 19c
IntelliJ IDEA

Funcionalidades
La aplicacion permitira:
Suma
Resta
Multiplicacion
Division
Guardar operaciones en Oracle
Consultar historial

Estructura del Proyecto
CalculadoraOracle/
│
├── src/
│   ├── Main.java
│   ├── ConexionOracle.java
│   ├── CalculadoraFrame.java
│   └── HistorialDAO.java
│
├── lib/
│   └── ojdbc11.jar

1. SCRIPT ORACLE 19c
Crear Tabla
CREATE TABLE HISTORIAL_CALCULADORA (
    ID NUMBER GENERATED ALWAYS AS IDENTITY,
    NUMERO1 NUMBER(10,2),
    NUMERO2 NUMBER(10,2),
    OPERACION VARCHAR2(20),
    RESULTADO NUMBER(10,2),
    FECHA_REGISTRO DATE DEFAULT SYSDATE,
    CONSTRAINT PK_HISTORIAL PRIMARY KEY (ID)
);

2. INSERTAR DATOS DE PRUEBA
INSERT INTO HISTORIAL_CALCULADORA
(NUMERO1, NUMERO2, OPERACION, RESULTADO)
VALUES (10, 5, 'SUMA', 15);

INSERT INTO HISTORIAL_CALCULADORA
(NUMERO1, NUMERO2, OPERACION, RESULTADO)
VALUES (20, 4, 'DIVISION', 5);

COMMIT;

3. DESCARGAR DRIVER JDBC ORACLE
Descargar

Driver JDBC oficial de Oracle.

Archivo recomendado
ojdbc11.jar

4. AGREGAR JDBC EN INTELLIJ IDEA
Pasos
File
Project Structure
Libraries
Add
Seleccionar:
ojdbc11.jar

5. CLASE ConexionOracle.java
import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionOracle {

    private static final String URL =
            "jdbc:oracle:thin:@localhost:1521:XE";

    private static final String USER = "SYSTEM";

    private static final String PASSWORD = "123456";

    public static Connection conectar() {

        try {

            Class.forName("oracle.jdbc.driver.OracleDriver");

            return DriverManager.getConnection(
                    URL,
                    USER,
                    PASSWORD
            );

        } catch (Exception e) {

            e.printStackTrace();
            return null;
        }
    }
}

6. CLASE HistorialDAO.java
import java.sql.Connection;
import java.sql.PreparedStatement;

public class HistorialDAO {

    public void guardarOperacion(
            double n1,
            double n2,
            String operacion,
            double resultado
    ) {

        String sql = """
                INSERT INTO HISTORIAL_CALCULADORA
                (NUMERO1, NUMERO2, OPERACION, RESULTADO)
                VALUES (?, ?, ?, ?)
                """;

        try (
                Connection cn = ConexionOracle.conectar();
                PreparedStatement ps = cn.prepareStatement(sql)
        ) {

            ps.setDouble(1, n1);
            ps.setDouble(2, n2);
            ps.setString(3, operacion);
            ps.setDouble(4, resultado);

            ps.executeUpdate();

            System.out.println("Operación guardada");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}

7. CLASE CalculadoraFrame.java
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

8. CLASE Main.java
public class Main {

    public static void main(String[] args) {

        javax.swing.SwingUtilities.invokeLater(() -> {

            new CalculadoraFrame().setVisible(true);

        });
    }
}

9. CONSULTAR HISTORIAL
SELECT * FROM HISTORIAL_CALCULADORA
ORDER BY ID DESC;

10. RESULTADO ESPERADO
La aplicación permitira:
Ingresar dos números
Seleccionar operación
Mostrar resultado
Guardar automáticamente en Oracle 19c

11. EJEMPLO DE REGISTROS GUARDADOS
ID	NUMERO1	NUMERO2	OPERACION	RESULTADO
1	  10	    5	      SUMA	    15
2	  20	    4	      DIVISION	5
3	  7	      3	      RESTA	    4

12. Mejoras Futuras
Puedes agregar:
Historial visual en JTable
Tema oscuro
Operaciones científicas
Exportar a PDF
Login de usuarios
Procedimientos almacenados Oracle
Trigger de auditoría
Arquitectura MVC

Conclusion
Esta aplicacion integra:
Java Swing
JDBC
Oracle 19c
Persistencia de datos
Interfaz grafica

permitiendo construir una calculadora funcional con almacenamiento de historial en base de datos Oracle .
:. . / .  
