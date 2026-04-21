package Modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Conexion {

    private static Connection conectar = null;
    private static boolean yaConectado = false;
    private final String usuario = obtenerConfig("DB_USER", "Sofia sa");
    private final String contraseña = obtenerConfig("DB_PASSWORD", "1234567");
    private final String bd = obtenerConfig("DB_NAME", "Inventario");
    private final String ip = obtenerConfig("DB_HOST", "localhost");
    private final String puerto = obtenerConfig("DB_PORT", "1433");
    private final String encrypt = obtenerConfig("DB_ENCRYPT", "true");
    private final String trustServerCertificate = obtenerConfig("DB_TRUST_SERVER_CERTIFICATE", "true");

    private String obtenerConfig(String clave, String valorPorDefecto) {
        String valorSistema = System.getProperty(clave);
        if (valorSistema != null && !valorSistema.trim().isEmpty()) {
            return valorSistema.trim();
        }

        String valorEntorno = System.getenv(clave);
        if (valorEntorno != null && !valorEntorno.trim().isEmpty()) {
            return valorEntorno.trim();
        }

        return valorPorDefecto;
    }

    public Connection establecerConexion() {
        try {
            if (conectar != null && !conectar.isClosed()) {
                return conectar;
            }
        } catch (SQLException e) {
            conectar = null;
        }

        try {
            String cadena = "jdbc:sqlserver://" + ip + ":" + puerto + ";"
                    + "databaseName=" + bd + ";"
                    + "encrypt=" + encrypt + ";"
                    + "trustServerCertificate=" + trustServerCertificate + ";";

            conectar = DriverManager.getConnection(cadena, usuario, contraseña);

            if (!yaConectado) {
                JOptionPane.showMessageDialog(null, "✅ Conectado a la base de datos");
                yaConectado = true;
            }
            return conectar;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "❌ Error al conectar a la base de datos:\n" + e.toString());
            return null;
        }
    }
}
