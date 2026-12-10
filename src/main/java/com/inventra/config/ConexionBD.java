package com.inventra.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.KeyStore;
import java.security.cert.CertificateFactory;
import java.util.Properties;

public final class ConexionBD {

    // PATRÓN DE DISEÑO SINGLETON:
    // Permite tener una única instancia de esta clase.
    private static final ConexionBD instancia = new ConexionBD();

 // Datos de conexión mediante variables de entorno.
    private static final String URL =
            System.getenv("INVENTRA_DB_URL");

    private static final String USUARIO =
            System.getenv("INVENTRA_DB_USER");

    // ENCAPSULAMIENTO:
    // El constructor es privado para evitar que
    // se creen otras instancias de esta clase.
    private ConexionBD() {
    }

    public static ConexionBD getInstancia() {
        return instancia;
    }

    // Método encargado de establecer la conexión segura.
    public Connection conectar() throws SQLException {

        String password = System.getenv("INVENTRA_DB_PASSWORD");

        if (password == null || password.isBlank()) {
            throw new SQLException(
                "No se ha configurado la contraseña de MySQL.");
        }

        try {
            // Cargamos el certificado proporcionado por el profesor.
            KeyStore almacen = KeyStore.getInstance("PKCS12");
            almacen.load(null, null);

            try (InputStream certificado =
                    getClass().getResourceAsStream("/ca.pem")) {

                if (certificado == null) {
                    throw new SQLException("No se encontró ca.pem");
                }

                CertificateFactory fabrica =
                    CertificateFactory.getInstance("X.509");

                almacen.setCertificateEntry(
                    "aiven-ca",
                    fabrica.generateCertificate(certificado));
            }

            Path archivo = Files.createTempFile(
                "inventra-trust-", ".p12");

            try {
                try (OutputStream salida =
                        Files.newOutputStream(archivo)) {

                    almacen.store(salida, "inventra".toCharArray());
                }

                Properties propiedades = new Properties();

                propiedades.setProperty("user", USUARIO);
                propiedades.setProperty("password", password);
                propiedades.setProperty("sslMode", "VERIFY_IDENTITY");

                propiedades.setProperty(
                    "trustCertificateKeyStoreUrl",
                    archivo.toUri().toString());

                propiedades.setProperty(
                    "trustCertificateKeyStoreType", "PKCS12");

                propiedades.setProperty(
                    "trustCertificateKeyStorePassword", "inventra");

                propiedades.setProperty("connectTimeout", "10000");

                return DriverManager.getConnection(URL, propiedades);

            } finally {
                Files.deleteIfExists(archivo);
            }

        } catch (Exception e) {
            throw new SQLException(
                "Error al conectar con MySQL: " + e.getMessage(), e);
        }
    }
}