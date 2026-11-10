import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;

public class 00 {
   private String 5 = null;
   private boolean 8 = false;

   public static void main(String[] var0) {
      byte var1 = 0;

      try {
         00 var2 = 1(var0);
         if (var2 != null) {
            var2.4();
         }
      } catch (Exception var3) {
         System.err.println(var3);
         var3.printStackTrace(System.err);
         var1 = 1;
      }

      System.exit(var1);
   }

   public static 00 _/* $VF was: 1*/(String[] var0) {
      00 var1 = new 00();
      if (!var1.6(var0)) {
         var1 = null;
      }

      return var1;
   }

   private _0/* $VF was: 00*/() {
   }

   public _0/* $VF was: 00*/(String var1) {
      this.8(var1);
   }

   protected void _/* $VF was: 8*/(String var1) {
      this.5 = var1;
   }

   protected boolean _/* $VF was: 6*/(String[] var1) {
      boolean var2 = false;
      if (var1.length == 1) {
         this.8(var1[0]);
         var2 = true;
         this.8 = false;
      } else if (var1.length == 2) {
         if (!var1[0].equals("-url")) {
            this.6();
         } else {
            this.8(var1[1]);
            var2 = true;
            this.8 = true;
         }
      } else {
         this.6();
      }

      return var2;
   }

   public void _/* $VF was: 6*/() {
      System.out.println("Usage: jlp [-url] <filename>");
      System.out.println("");
      System.out.println(" e.g. : java javazoom.jl.player.jlp localfile.mp3");
      System.out.println("        java javazoom.jl.player.jlp -url http://www.server.com/remotefile.mp3");
      System.out.println("        java javazoom.jl.player.jlp -url http://www.shoutcastserver.com:8000");
   }

   public void _/* $VF was: 4*/() throws 6w {
      try {
         System.out.println("playing " + this.5 + "...");
         Object var1 = null;
         if (this.8) {
            var1 = this.7();
         } else {
            var1 = this.9();
         }

         1I var2 = this.6();
         9 var3 = new 9((InputStream)var1, var2);
         var3.3();
      } catch (IOException var4) {
         throw new 6w("Problem playing file " + this.5, var4);
      } catch (Exception var5) {
         throw new 6w("Problem playing file " + this.5, var5);
      }
   }

   protected InputStream _/* $VF was: 7*/() throws Exception {
      URL var1 = new URL(this.5);
      InputStream var2 = var1.openStream();
      return new BufferedInputStream(var2);
   }

   protected InputStream _/* $VF was: 9*/() throws IOException {
      FileInputStream var1 = new FileInputStream(this.5);
      return new BufferedInputStream(var1);
   }

   protected 1I _/* $VF was: 6*/() throws 6w {
      return 9L.0().8();
   }
}
