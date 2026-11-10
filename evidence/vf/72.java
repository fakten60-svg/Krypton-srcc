public class 72 implements Runnable {
   final 2b 9;

   _2/* $VF was: 72*/(2b var1) {
      this.9 = var1;
   }

   @Override
   public void run() {
      if (!2b.0(this.9).isDone()) {
         2b.7(this.9, new 1v(this.9.4("timeout")));
      }
   }
}
