package com.example.tp11_dm;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.telephony.TelephonyManager;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import com.example.tp11_dm.envoi.EnvoiCoordonnee;
import com.example.tp11_dm.modele.Coordonnee;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private static final int CODE_PERMISSION = 42;
    private TextView tvAffichage;
    private EnvoiCoordonnee envoiCoordonnee;
    private LocationManager gestLocalisations;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvAffichage      = findViewById(R.id.tvAffichage);
        envoiCoordonnee  = new EnvoiCoordonnee(getApplicationContext());
        gestLocalisations = (LocationManager) getSystemService(
                                Context.LOCATION_SERVICE);

        demanderPermissions();
    }

    private void demanderPermissions() {
        boolean fineOk = ActivityCompat.checkSelfPermission(this,
            Manifest.permission.ACCESS_FINE_LOCATION)
            == PackageManager.PERMISSION_GRANTED;
        boolean phoneOk = ActivityCompat.checkSelfPermission(this,
            Manifest.permission.READ_PHONE_STATE)
            == PackageManager.PERMISSION_GRANTED;

        if (!fineOk || !phoneOk) {
            ActivityCompat.requestPermissions(this, new String[]{
                Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.ACCESS_COARSE_LOCATION,
                Manifest.permission.READ_PHONE_STATE
            }, CODE_PERMISSION);
        } else {
            demarrerEcouteGPS();
        }
    }

    @Override
    public void onRequestPermissionsResult(int code, String[] perms,
                                           int[] resultats) {
        super.onRequestPermissionsResult(code, perms, resultats);
        if (code == CODE_PERMISSION) demarrerEcouteGPS();
    }

    private void demarrerEcouteGPS() {
        if (ActivityCompat.checkSelfPermission(this,
                Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) return;

        gestLocalisations.requestLocationUpdates(
            LocationManager.GPS_PROVIDER,
            60000,
            150,
            new LocationListener() {
                @Override
                public void onLocationChanged(Location loc) {
                    double lat = loc.getLatitude();
                    double lon = loc.getLongitude();
                    double alt = loc.getAltitude();
                    float  prec = loc.getAccuracy();

                    String affichage = "Lat : "  + lat
                        + "\nLon : "  + lon
                        + "\nAlt : "  + alt + " m"
                        + "\nPrécision : " + prec + " m";

                    tvAffichage.setText(affichage);

                    String date = new SimpleDateFormat(
                        "yyyy-MM-dd HH:mm:ss", Locale.getDefault())
                        .format(new Date());

                    String imei = obtenirImei();

                    Coordonnee c = new Coordonnee(0, lat, lon, date, imei);
                    transmettreAuServeur(c);
                }

                @Override public void onStatusChanged(String p, int s, Bundle b) {}
                @Override public void onProviderEnabled(String p) {
                    Toast.makeText(getApplicationContext(),
                        "GPS activé : " + p, Toast.LENGTH_SHORT).show();
                }
                @Override public void onProviderDisabled(String p) {
                    Toast.makeText(getApplicationContext(),
                        "GPS désactivé : " + p, Toast.LENGTH_SHORT).show();
                }
            }
        );
    }

    private String obtenirImei() {
        try {
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.Q) {
                return android.provider.Settings.Secure.getString(
                        getContentResolver(),
                        android.provider.Settings.Secure.ANDROID_ID
                );
            }
            if (ActivityCompat.checkSelfPermission(this,
                    Manifest.permission.READ_PHONE_STATE)
                    != PackageManager.PERMISSION_GRANTED) {
                return "inconnu";
            }
            TelephonyManager tm = (TelephonyManager)
                    getSystemService(Context.TELEPHONY_SERVICE);
            String id = tm.getDeviceId();
            return id != null ? id : "inconnu";
        } catch (Exception e) {
            return "inconnu";
        }
    }

    private void transmettreAuServeur(Coordonnee c) {
        envoiCoordonnee.transmettre(
            String.valueOf(c.getLat()),
            String.valueOf(c.getLon()),
            c.getHorodatage(),
            c.getIdentifiantAppareil(),
            new EnvoiCoordonnee.OnReponseListener() {
                @Override
                public void onSucces(String msg) {
                    Toast.makeText(getApplicationContext(),
                        "Serveur : " + msg, Toast.LENGTH_SHORT).show();
                }
                @Override
                public void onEchec(String err) {
                    Toast.makeText(getApplicationContext(),
                        err, Toast.LENGTH_SHORT).show();
                }
            }
        );
    }
}