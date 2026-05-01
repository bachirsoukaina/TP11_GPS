package com.example.tp11_dm.modele;

public class Coordonnee {
    private int numero;
    private double lat;
    private double lon;
    private String horodatage;
    private String identifiantAppareil;

    public Coordonnee(int numero, double lat, double lon,
                      String horodatage, String identifiantAppareil) {
        this.numero = numero;
        this.lat = lat;
        this.lon = lon;
        this.horodatage = horodatage;
        this.identifiantAppareil = identifiantAppareil;
    }

    public int getNumero() { return numero; }
    public void setNumero(int numero) { this.numero = numero; }

    public double getLat() { return lat; }
    public void setLat(double lat) { this.lat = lat; }

    public double getLon() { return lon; }
    public void setLon(double lon) { this.lon = lon; }

    public String getHorodatage() { return horodatage; }
    public void setHorodatage(String horodatage) { this.horodatage = horodatage; }

    public String getIdentifiantAppareil() { return identifiantAppareil; }
    public void setIdentifiantAppareil(String id) { this.identifiantAppareil = id; }
}