package com.example.mad;
import android.app.Activity;
import android.os.Bundle;
import android.widget.Toast;
import android.content.ContentValues;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteDatabase;
import android.database.Cursor;

public class DatabaseActivity extends Activity {
  DBHelper dbh;
  @Override protected void onCreate(Bundle s){
    super.onCreate(s);
    dbh = new DBHelper(this);
    SQLiteDatabase db = dbh.getWritableDatabase();
    ContentValues cv = new ContentValues();
    cv.put("name","Alice"); cv.put("score", 90);
    db.insert("players", null, cv);
    Cursor c = db.query("players", new String[]{"name","score"}, null, null, null, null, null);
    if(c.moveToFirst()){
      Toast.makeText(this, "First player: " + c.getString(0) + " score:" + c.getInt(1), Toast.LENGTH_LONG).show();
    }
    c.close();
    db.close();
  }
  static class DBHelper extends SQLiteOpenHelper {
    DBHelper(android.content.Context ctx){ super(ctx, "game.db", null, 1); }
    @Override public void onCreate(SQLiteDatabase db){
      db.execSQL("CREATE TABLE players (_id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, score INTEGER);");
    }
    @Override public void onUpgrade(SQLiteDatabase db,int o,int n){ db.execSQL("DROP TABLE IF EXISTS players"); onCreate(db); }
  }
}
