package com.otman.toolsforallmobile.mock;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.location.LocationManager;
import android.os.SystemClock;
import android.util.Log;
import android.widget.Toast;

/**
 * Reçoit les coordonnées envoyées par câble (adb) depuis ToolsForAllMobile sur
 * l'ordinateur, et les donne au système comme position fictive.
 *
 * Déclenché par :
 *   adb shell am broadcast -a com.otman.toolsforallmobile.mock.SET \
 *       -n com.otman.toolsforallmobile.mock/.SetReceiver \
 *       --es lat "48.8584" --es lon "2.2945"
 *
 * Pré-requis sur le téléphone (une seule fois) :
 *   Options développeur > « Application de position fictive » = ToolsForAllMobile.
 */
public class SetReceiver extends BroadcastReceiver {

    private static final String TAG = "TFAM-mock";
    private static final String PROVIDER = LocationManager.GPS_PROVIDER;

    @Override
    public void onReceive(Context context, Intent intent) {
        String latS = intent.getStringExtra("lat");
        String lonS = intent.getStringExtra("lon");
        if (latS == null || lonS == null) {
            Log.w(TAG, "lat/lon manquants");
            return;
        }
        final double lat, lon;
        try {
            lat = Double.parseDouble(latS);
            lon = Double.parseDouble(lonS);
        } catch (NumberFormatException e) {
            Log.w(TAG, "lat/lon invalides : " + latS + " / " + lonS);
            return;
        }

        LocationManager lm =
                (LocationManager) context.getSystemService(Context.LOCATION_SERVICE);
        if (lm == null) { Log.e(TAG, "LocationManager indisponible"); return; }

        try {
            // Enregistre notre fournisseur de test (ignore si déjà fait).
            try {
                lm.addTestProvider(PROVIDER,
                        false, false, false, false,
                        true, true, true,
                        android.location.Criteria.POWER_LOW,
                        android.location.Criteria.ACCURACY_FINE);
            } catch (IllegalArgumentException ignore) {
                // déjà ajouté
            }
            lm.setTestProviderEnabled(PROVIDER, true);

            Location loc = new Location(PROVIDER);
            loc.setLatitude(lat);
            loc.setLongitude(lon);
            loc.setAltitude(0);
            loc.setAccuracy(5f);
            loc.setTime(System.currentTimeMillis());
            loc.setElapsedRealtimeNanos(SystemClock.elapsedRealtimeNanos());
            loc.setBearing(0f);
            loc.setSpeed(0f);

            lm.setTestProviderLocation(PROVIDER, loc);
            Log.i(TAG, "Position fictive : " + lat + ", " + lon);
            Toast.makeText(context,
                    "Position : " + lat + ", " + lon, Toast.LENGTH_SHORT).show();
        } catch (SecurityException e) {
            Log.e(TAG, "Pas autorisé comme app de position fictive", e);
            Toast.makeText(context,
                    "Active ToolsForAllMobile comme « app de position fictive » dans les options développeur.",
                    Toast.LENGTH_LONG).show();
        } catch (Exception e) {
            Log.e(TAG, "Échec", e);
        }
    }
}
