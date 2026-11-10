import java.io.PrintStream;

public class 6w extends Exception {
   private Throwable 5;

   public _w/* $VF was: 6w*/() {
   }

   public _w/* $VF was: 6w*/(String var1) {
      super(var1);
   }

   public _w/* $VF was: 6w*/(String var1, Throwable var2) {
      super(var1);
      this.5 = var2;
   }

   public Throwable _/* $VF was: 8*/() {
      return this.5;
   }

   @Override
   public void printStackTrace() {
      this.printStackTrace(System.err);
   }

   @Override
   public void printStackTrace(PrintStream var1) {
      if (this.5 == null) {
         super.printStackTrace(var1);
      } else {
         this.5.printStackTrace();
      }
   }
}
