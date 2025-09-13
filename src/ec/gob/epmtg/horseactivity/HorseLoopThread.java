package ec.gob.epmtg.horseactivity;

import android.graphics.Canvas;
import android.view.SurfaceHolder;

public class HorseLoopThread extends Thread{

   // Surface holder that can access the physical surface
   private SurfaceHolder MySurfaceHolder;
   // The actual view that handles inputs
   // and draws to the surface
   private HorseView MyHorseView;
   private boolean myThreadRun = false;
   //private long GameTime;

   public HorseLoopThread(SurfaceHolder surfaceHolder, HorseView surfaceView) {
       MySurfaceHolder = surfaceHolder;
       MyHorseView = surfaceView;
   }

   public void setRunning(boolean b) {
       myThreadRun = b;
   }

   @Override
   public void run() {
       while (myThreadRun) {
           Canvas c = null;
           try {
               c = MySurfaceHolder.lockCanvas(null);
               synchronized (MySurfaceHolder) {
                   MyHorseView.onDraw(c);
               }
           } finally {
               if (c != null) {
                   MySurfaceHolder.unlockCanvasAndPost(c);
               }
           }
       }
   }
}
