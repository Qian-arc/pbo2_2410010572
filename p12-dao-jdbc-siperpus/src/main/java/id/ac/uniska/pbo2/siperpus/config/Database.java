/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.config;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 *
 * @author ASUS TUF
 */

public final class Database {

    private static final String FILE_KONFIG = "config.properties";
    private static final Properties PROPS = muatKonfigurasi();

    private Database() {
    }

    private static Properties muatKonfigurasi() {
        Properties props = new Properties();
        Path jalur = Path.of(FILE_KONFIG);
        try (InputStream in = Files.newInputStream(jalur)) {
            props.load(in);
            return props;
        } catch (IOException e) {
            throw new IllegalStateException(
                    "Gagal membaca " + FILE_KONFIG + " di folder proyek.", e);
        }
    }

    public static Connection bukaKoneksi() throws SQLException {
        String url = PROPS.getProperty("db.url");
        String user = PROPS.getProperty("db.user");
        String password = PROPS.getProperty("db.password", "");
        return DriverManager.getConnection(url, user, password);
    }
}