import java.io.PrintWriter;

public class 0j implements 92 {
   public static final int 2 = 0;
   public static final int 1 = 1;
   public static final int 7 = 2;
   public static final int 5 = 7;
   public static final int 9 = 10;
   private PrintWriter 3;
   private int 4;

   public static 0j _/* $VF was: 1*/(int var0) {
      return new 0j(new PrintWriter(System.out, true), var0);
   }

   public _j/* $VF was: 0j*/(PrintWriter var1, int var2) {
      this.3 = var1;
      this.4 = var2;
   }

   public boolean _/* $VF was: 2*/(int var1) {
      return this.4 >= var1;
   }

   @Override
   public void _/* $VF was: 3*/(int var1, int var2, int var3) {
      if (this.2(2)) {
         switch (var1) {
            case 2:
               if (var3 == 0) {
                  var3 = 1;
               }

               this.3.println();
               this.3.println("Converted " + var3 + " frames in " + var2 + " ms (" + var2 / var3 + " ms per frame.)");
         }
      }
   }

   @Override
   public void _/* $VF was: 6*/(int var1, 1e var2) {
      if (var1 == 0 && this.2(2)) {
         String var4 = var2.toString();
         this.3.println("File is a " + var4);
      } else if (this.2(10)) {
         String var3 = var2.toString();
         this.3.println("Prased frame " + var1 + ": " + var3);
      }
   }

   @Override
   public void _/* $VF was: 0*/(int var1, 1e var2) {
      if (var1 == 0 && this.2(2)) {
         String var4 = var2.toString();
         this.3.println("File is a " + var4);
      } else if (this.2(10)) {
         String var3 = var2.toString();
         this.3.println("Read frame " + var1 + ": " + var3);
      }
   }

   @Override
   public void _/* $VF was: 1*/(int var1, 1e var2, 0k var3) {
      if (this.2(10)) {
         String var4 = var2.toString();
         this.3.println("Decoded frame " + var1 + ": " + var4);
         this.3.println("Output: " + var3);
      } else if (this.2(2)) {
         if (var1 == 0) {
            this.3.print("Converting.");
            this.3.flush();
         }

         if (var1 % 10 == 0) {
            this.3.print('.');
            this.3.flush();
         }
      }
   }

   @Override
   public boolean _/* $VF was: 4*/(Throwable var1) {
      if (this.4 > 0) {
         var1.printStackTrace(this.3);
         this.3.flush();
      }

      return false;
   }
}
