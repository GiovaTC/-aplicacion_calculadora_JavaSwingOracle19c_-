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
            System.out.println("OPERACION GUARDADA! ");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}   
