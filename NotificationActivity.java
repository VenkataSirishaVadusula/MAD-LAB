package com.example.mad;
import android.app.Activity;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import android.content.Intent;

public class NotificationActivity extends Activity {
  private static final String CH_ID = "mad_channel";
  @Override protected void onCreate(Bundle s){
    super.onCreate(s);
    createChannel();
    NotificationManager nm = (NotificationManager)getSystemService(NOTIFICATION_SERVICE);
    Intent i = new Intent(this, NotificationActivity.class);
    PendingIntent pi = PendingIntent.getActivity(this,0,i,PendingIntent.FLAG_IMMUTABLE);
    NotificationCompat.Builder nb = new NotificationCompat.Builder(this, CH_ID)
      .setContentTitle("Sample Notification")
      .setContentText("Hello from MAD")
      .setSmallIcon(android.R.drawable.ic_dialog_info)
      .setContentIntent(pi)
      .setAutoCancel(true);
    nm.notify(1001, nb.build());
  }
  private void createChannel(){
    if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.O){
      NotificationChannel ch = new NotificationChannel(CH_ID, "MAD Channel", NotificationManager.IMPORTANCE_DEFAULT);
      ((NotificationManager)getSystemService(NOTIFICATION_SERVICE)).createNotificationChannel(ch);
    }
  }
}
