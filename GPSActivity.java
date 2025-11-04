package com.example.mad;
import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;
import com.google.android.gms.location.*;

public class GPSActivity extends Activity {
  private FusedLocationProviderClient client;
  private TextView tv;
  @Override protected void onCreate(Bundle s){
    super.onCreate(s);
    tv = new TextView(this); tv.setText("Waiting for location...");
    setContentView(tv);
    client = LocationServices.getFusedLocationProviderClient(this);
    // NOTE: must check/request ACCESS_FINE_LOCATION runtime permission before calling getLastLocation
    client.getLastLocation().addOnSuccessListener(loc -> {
      if(loc!=null) tv.setText("Lat: " + loc.getLatitude() + " Lon: " + loc.getLongitude());
      else tv.setText("Location null - request updates");
    });
  }
}

/*
Manifest entries required:
<uses-permission android:name="android.permission.ACCESS_FINE_LOCATION"/>
Add Google Play Services location dependency in build.gradle:
implementation 'com.google.android.gms:play-services-location:21.0.1'
Also request runtime permission on Android 6+ before accessing location.
*/
