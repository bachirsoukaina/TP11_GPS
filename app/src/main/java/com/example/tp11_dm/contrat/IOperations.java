package com.example.tp11_dm.contrat;

public interface IOperations<T> {
    void enregistrer(T objet);
    void modifier(T objet);
    void supprimer(T objet);
    T chercherParId(int id);
    java.util.List<T> toutRecuperer();
}