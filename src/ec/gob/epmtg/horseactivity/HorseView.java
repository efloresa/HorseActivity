package ec.gob.epmtg.horseactivity;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.view.SurfaceHolder;
import android.view.SurfaceHolder.Callback;
import android.view.SurfaceView;

public class HorseView extends SurfaceView implements Callback {
    
   private HorseLoopThread thread;
   public HorseAnimatedSprite rocinante;

   private long GameTime;

   public HorseView(Context context) {
       super(context);
       getHolder().addCallback(this);
       thread = new HorseLoopThread(getHolder(), this);
       //creacion de la gráfica animada
       rocinante = new HorseAnimatedSprite(
               BitmapFactory.decodeResource(getResources(), R.drawable.the_horse)
               , 5, 10          // posicion inicial donde va a quedar la escena
               , 243, 374      // ancho y alto del sprite
               , 18, 25        //offset_x y offset_y
               , 6, 10         // FPS y número de frames de la animación
               , 4);           // número de columnas
   }
    
   @Override
   protected void onDraw(Canvas canvas) {
       GameTime = System.currentTimeMillis(); // tomo el tiempo del sistema antes de dibujar el frame
       rocinante.Update(GameTime);  //reviso tiempo transcurrido y selecciono frame correspondiente
       canvas.drawColor(Color.BLACK);
       rocinante.draw(canvas);
        
   }

   @Override
   public void surfaceChanged(SurfaceHolder arg0, int arg1, int arg2, int arg3) {
   }

   @Override
   public void surfaceCreated(SurfaceHolder holder) {
       thread.setRunning(true);
       thread.start();
   }

   @Override
   public void surfaceDestroyed(SurfaceHolder holder) {
       boolean retry = true;
       thread.setRunning(false);
       while (retry) {
           try {
               thread.join();
               retry = false;
           } catch (InterruptedException e) {
           }
       }
   }
}
