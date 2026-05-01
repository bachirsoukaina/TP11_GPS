package com.example.tp11_dm.reseau;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnexionBD {
    private static final String HOTE = "localhost";
    private static final String BASE = "localisation";
    private static final String UTILISATEUR = "root";
    private static final String MOT_DE_PASSE = "";

    private Connection conn;

    public ConnexionBD() {
        try {
            Class.forName("com.mysql.jdbc.Driver");
            String url = "jdbc:mysql://" + HOTE + "/" + BASE
                       + "?characterEncoding=utf8mb4";
            conn = DriverManager.getConnection(url, UTILISATEUR, MOT_DE_PASSE);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Connection getConn() {
        return conn;
    }
}