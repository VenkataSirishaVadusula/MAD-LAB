package com.example.mad;
import android.app.Activity;
import android.os.Bundle;
import android.os.Environment;
import android.widget.Toast;
import java.io.File;
import java.io.FileOutputStream;

public class SDCardActivity extends Activity {
  @Override protected void onCreate(Bundle s){
    super.onCreate(s);
    // Ensure WRITE_EXTERNAL_STORAGE permission (if targeting legacy) or use scoped storage APIs
    try {
      File dir = getExternalFilesDir("MAD"); // app-specific external dir
      if(dir != null) {
        File f = new File(dir, "sample.txt");
        FileOutputStream fos = new FileOutputStream(f);
        fos.write("Hello SD Card".getBytes());
        fos.close();
        Toast.makeText(this, "Wrote to " + f.getAbsolutePath(), Toast.LENGTH_LONG).show();
      } else {
        Toast.makeText(this, "External storage not available", Toast.LENGTH_LONG).show();
      }
    } catch(Exception e){ Toast.makeText(this, "Error: "+e.getMessage(), Toast.LENGTH_LONG).show(); }
  }
}
