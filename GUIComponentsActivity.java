package com.example.mad;
import android.app.Activity;
import android.graphics.Typeface;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Button;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;

/*
Layout (copy into res/layout/activity_gui.xml) if preferred:
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout ... android:orientation="vertical" android:padding="16dp">
  <TextView android:id="@+id/title" android:text="Sample GUI" android:textSize="24sp" />
  <Button android:id="@+id/myButton" android:text="Click me" />
</LinearLayout>
*/

public class GUIComponentsActivity extends Activity {
  @Override protected void onCreate(Bundle s) {
    super.onCreate(s);
    LinearLayout ll = new LinearLayout(this);
    ll.setOrientation(LinearLayout.VERTICAL);
    ll.setPadding(40,40,40,40);
    TextView tv = new TextView(this);
    tv.setText("Hello GUI Components");
    tv.setTextSize(22f);
    tv.setTypeface(Typeface.SANS_SERIF, Typeface.BOLD_ITALIC);
    tv.setTextColor(0xFF2E7D32); // color
    tv.setGravity(Gravity.CENTER);
    Button btn = new Button(this);
    btn.setText("Press");
    btn.setBackgroundColor(0xFF90CAF9);
    ll.addView(tv);
    ll.addView(btn);
    setContentView(ll);
    btn.setOnClickListener(new View.OnClickListener(){ public void onClick(View v){
      tv.setText("Button pressed");
    }});
  }
}
