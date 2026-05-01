package com.example.tp11_dm.service;

import com.example.tp11_dm.contrat.IOperations;
import com.example.tp11_dm.modele.Coordonnee;
import com.example.tp11_dm.reseau.ConnexionBD;

import java.util.List;

public class GestionCoordonneesService implements IOperations<Coordonnee> {
    private ConnexionBD connexionBD;

    public GestionCoordonneesService() {
        this.connexionBD = new ConnexionBD();
    }

    @Override
    public void enregistrer(Coordonnee c) {
        try {
            String requete = "INSERT INTO position(latitude, longitude, "
                           + "date_position, imei) VALUES(?,?,?,?)";
            java.sql.PreparedStatement stmt =
                connexionBD.getConn().prepareStatement(requete);
            stmt.setDouble(1, c.getLat());
            stmt.setDouble(2, c.getLon());
            stmt.setString(3, c.getHorodatage());
            stmt.setString(4, c.getIdentifiantAppareil());
            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override public void modifier(Coordonnee c) {}
    @Override public void supprimer(Coordonnee c) {}
    @Override public Coordonnee chercherParId(int id) { return null; }
    @Override public List<Coordonnee> toutRecuperer() { return null; }
}