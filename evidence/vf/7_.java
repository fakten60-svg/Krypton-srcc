import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

public class 7_ {
   public synchronized void _/* $VF was: 5*/(String var1, String var2) throws 6w {
      this.2(var1, var2, null, null);
   }

   public synchronized void _/* $VF was: 3*/(String var1, String var2, 92 var3) throws 6w {
      this.2(var1, var2, var3, null);
   }

   public void _/* $VF was: 2*/(String var1, String var2, 92 var3, 9P var4) throws 6w {
      if (var2.length() == 0) {
         var2 = null;
      }

      try {
         InputStream var5 = this.1(var1);
         this.6(var5, var2, var3, var4);
         var5.close();
      } catch (IOException var6) {
         throw new 6w(var6.getLocalizedMessage(), var6);
      }
   }

   public synchronized void _/* $VF was: 6*/(InputStream var1, String var2, 92 var3, 9P var4) throws 6w {
      if (var3 == null) {
         var3 = 0j.1(0);
      }

      try {
         if (!(var1 instanceof BufferedInputStream)) {
            var1 = new BufferedInputStream((InputStream)var1);
         }

         int var5 = -1;
         if (var1.markSupported()) {
            var1.mark(-1);
            var5 = this.9((InputStream)var1);
            var1.reset();
         }

         ((92)var3).3(1, var5, 0);
         0_ var6 = null;
         3i var7 = new 3i(var4);
         5o var8 = new 5o((InputStream)var1);
         if (var5 == -1) {
            var5 = Integer.MAX_VALUE;
         }

         int var9 = 0;
         long var10 = System.currentTimeMillis();

         try {
            for (; var9 < var5; var9++) {
               try {
                  1e var12 = var8.3();
                  if (var12 == null) {
                     break;
                  }

                  ((92)var3).0(var9, var12);
                  if (var6 == null) {
                     int var23 = var12.6() == 3 ? 1 : 2;
                     int var14 = var12.8();
                     var6 = new 0_(var23, var14, var2);
                     var7.8(var6);
                  }

                  0k var24 = var7.4(var12, var8);
                  if (var24 != var6) {
                     throw new InternalError("Output buffers are different.");
                  }

                  ((92)var3).1(var9, var12, var6);
                  var8.5();
               } catch (Exception var19) {
                  boolean var13 = !((92)var3).4(var19);
                  if (var13) {
                     throw new 6w(var19.getLocalizedMessage(), var19);
                  }
               }
            }
         } finally {
            if (var6 != null) {
               var6.1();
            }
         }

         int var22 = (int)(System.currentTimeMillis() - var10);
         ((92)var3).3(2, var22, var9);
      } catch (IOException var21) {
         throw new 6w(var21.getLocalizedMessage(), var21);
      }
   }

   protected int _/* $VF was: 9*/(InputStream var1) {
      return -1;
   }

   protected InputStream _/* $VF was: 1*/(String var1) throws IOException {
      File var2 = new File(var1);
      FileInputStream var3 = new FileInputStream(var2);
      return new BufferedInputStream(var3);
   }
}
