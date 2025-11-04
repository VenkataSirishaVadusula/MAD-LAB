package com.example.mad;
import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.widget.TextView;

public class MultithreadingActivity extends Activity {
  private Handler h = new Handler();
  private TextView tv;
  @Override protected void onCreate(Bundle s){
    super.onCreate(s);
    tv = new TextView(this); tv.setText("Counting...");
    setContentView(tv);
    new Thread(new Runnable(){
      public void run(){
        for(int i=1;i<=10;i++){
          final int val = i;
          try{ Thread.sleep(500); } catch(InterruptedException e){}
          h.post(new Runnable(){ public void run(){ tv.setText("Count: "+ val); }});
        }
      }
    }).start();
  }
}
