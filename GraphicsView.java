package com.example.mad;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.util.AttributeSet;

public class GraphicsView extends View {
  private Paint p = new Paint();
  public GraphicsView(Context c){ super(c); init(); }
  public GraphicsView(Context c, AttributeSet a){ super(c,a); init(); }
  private void init(){ p.setAntiAlias(true); p.setStrokeWidth(4); }
  @Override protected void onDraw(Canvas canvas){
    super.onDraw(canvas);
    p.setStyle(Paint.Style.STROKE); p.setColor(0xFF1565C0);
    canvas.drawRect(50,50,300,200,p);
    p.setColor(0xFFEF5350); p.setStyle(Paint.Style.FILL);
    canvas.drawCircle(180,350,60,p);
    p.setColor(0xFF2E7D32); p.setStrokeWidth(6); p.setStyle(Paint.Style.STROKE);
    canvas.drawLine(20,500,400,500,p);
  }
}
/*
Usage: place <com.example.mad.GraphicsView android:layout_width="match_parent" android:layout_height="match_parent"/>
in an activity layout or instantiate programmatically.
*/
