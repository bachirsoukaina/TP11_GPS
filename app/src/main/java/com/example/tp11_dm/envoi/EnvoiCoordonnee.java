package com.example.tp11_dm.envoi;

import android.content.Context;
import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import java.util.HashMap;
import java.util.Map;

public class EnvoiCoordonnee {
    private static final String URL_SERVEUR =
        "http://VOTRE_IP/localisation/createPosition.php";

    private RequestQueue file;

    public EnvoiCoordonnee(Context ctx) {
        this.file = Volley.newRequestQueue(ctx);
    }

    public void transmettre(final String lat, final String lon,
                            final String date, final String imei,
                            final OnReponseListener listener) {

        StringRequest req = new StringRequest(
            Request.Method.POST,
            URL_SERVEUR,
            response -> listener.onSucces(response),
            error   -> listener.onEchec("Échec réseau")
        ) {
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> donnees = new HashMap<>();
                donnees.put("latitude",      lat);
                donnees.put("longitude",     lon);
                donnees.put("date_position", date);
                donnees.put("imei",          imei);
                return donnees;
            }
        };

        file.add(req);
    }

    public interface OnReponseListener {
        void onSucces(String message);
        void onEchec(String erreur);
    }
}