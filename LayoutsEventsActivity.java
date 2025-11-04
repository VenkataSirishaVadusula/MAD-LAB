package com.example.mad;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.EditText;
import android.widget.Button;
import android.widget.TextView;

public class LayoutsEventsActivity extends Activity {
  @Override protected void onCreate(Bundle s){
    super.onCreate(s);
    LinearLayout root = new LinearLayout(this);
    root.setOrientation(LinearLayout.VERTICAL);
    final EditText input = new EditText(this);
    input.setHint("Type here");
    Button btn = new Button(this);
    btn.setText("Show");
    final TextView out = new TextView(this);
    root.addView(input);
    root.addView(btn);
    root.addView(out);
    setContentView(root);
    btn.setOnClickListener(new View.OnClickListener(){ public void onClick(View v){
      out.setText("You typed: " + input.getText().toString());
    }});
  }
}
