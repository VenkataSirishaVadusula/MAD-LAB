package com.example.mad;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.telephony.SmsMessage;
import android.widget.Toast;

public class SmsAlertReceiver extends BroadcastReceiver {
  @Override public void onReceive(Context ctx, Intent intent){
    Bundle b = intent.getExtras();
    if(b != null){
      Object[] pdus = (Object[]) b.get("pdus");
      if(pdus != null){
        for(Object p : pdus){
          SmsMessage msg = SmsMessage.createFromPdu((byte[])p);
          String from = msg.getOriginatingAddress();
          String body = msg.getMessageBody();
          Toast.makeText(ctx, "SMS from " + from + ": " + body, Toast.LENGTH_LONG).show();
          // could create notification or alert dialog via an Activity intent
        }
      }
    }
  }
}

/*
Manifest entries:
<uses-permission android:name="android.permission.RECEIVE_SMS"/>
<receiver android:name=".SmsAlertReceiver">
  <intent-filter>
    <action android:name="android.provider.Telephony.SMS_RECEIVED"/>
  </intent-filter>
</receiver>

Note: On modern Android, SMS receive requires SMS permissions and user approval; test on appropriate device/emulator with SMS support.
*/
