import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

public class 6P {
   public static void main(String[] var0) {
      6P var1 = new 6P();
      if (var0.length != 1) {
         var1.8();
         System.exit(0);
      } else {
         try {
            var1.7(var0[0]);
         } catch (Exception var3) {
            System.err.println(var3.getMessage());
            System.exit(0);
         }
      }
   }

   public void _/* $VF was: 7*/(String var1) throws 6w, IOException {
      2V var2 = new 2V(this);
      5(new File(var1), var2);
   }

   public void _/* $VF was: 8*/() {
      System.out.println("Usage: jla <filename>");
      System.out.println("");
      System.out.println(" e.g. : java javazoom.jl.player.advanced.jlap localfile.mp3");
   }

   public static 04 _/* $VF was: 5*/(File var0, 2M var1) throws IOException, 6w {
      return 9(var0, 0, Integer.MAX_VALUE, var1);
   }

   public static 04 _/* $VF was: 9*/(File var0, int var1, int var2, 2M var3) throws IOException, 6w {
      return 2(new BufferedInputStream(new FileInputStream(var0)), var1, var2, var3);
   }

   public static 04 _/* $VF was: 2*/(InputStream var0, int var1, int var2, 2M var3) throws 6w {
      04 var4 = new 04(var0);
      var4.7(var3);
      new 9K(var4, var1, var2).start();
      return var4;
   }
}
