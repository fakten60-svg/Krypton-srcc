import java.applet.Applet;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;

public class 0P extends Applet implements Runnable {
   public static final String 3 = "audioURL";
   private 9 2 = null;
   private Thread 8 = null;
   private String 5 = null;

   protected 1I _/* $VF was: 4*/() throws 6w {
      return 9L.0().8();
   }

   protected InputStream _/* $VF was: 6*/() {
      InputStream var1 = null;

      try {
         URL var2 = this.4();
         if (var2 != null) {
            var1 = var2.openStream();
         }
      } catch (IOException var3) {
         System.err.println(var3);
      }

      return var1;
   }

   protected String _/* $VF was: 2*/() {
      String var1 = this.5;
      if (var1 == null) {
         var1 = this.getParameter("audioURL");
      }

      return var1;
   }

   protected URL _/* $VF was: 4*/() {
      String var1 = this.2();
      URL var2 = null;
      if (var1 != null) {
         try {
            var2 = new URL(this.getDocumentBase(), var1);
         } catch (Exception var4) {
            System.err.println(var4);
         }
      }

      return var2;
   }

   public void _/* $VF was: 5*/(String var1) {
      this.5 = var1;
   }

   public String _/* $VF was: 8*/() {
      return this.5;
   }

   protected void _/* $VF was: 9*/() throws 6w {
      if (this.2 != null) {
         this.2.0();
         this.2 = null;
         this.8 = null;
      }
   }

   protected void _/* $VF was: 5*/(InputStream var1, 1I var2) throws 6w {
      this.9();
      if (var1 != null && var2 != null) {
         this.2 = new 9(var1, var2);
         this.8 = this.8();
         this.8.start();
      }
   }

   protected Thread _/* $VF was: 8*/() {
      return new Thread(this, "Audio player thread");
   }

   @Override
   public void init() {
   }

   @Override
   public void start() {
      String var1 = this.2();

      try {
         InputStream var7 = this.6();
         1I var8 = this.4();
         this.5(var7, var8);
      } catch (6w var6) {
         6w var2 = var6;
         synchronized (System.err) {
            System.err.println("Unable to play " + var1);
            var2.printStackTrace(System.err);
         }
      }
   }

   @Override
   public void stop() {
      try {
         this.9();
      } catch (6w var2) {
         System.err.println(var2);
      }
   }

   @Override
   public void destroy() {
   }

   @Override
   public void run() {
      if (this.2 != null) {
         try {
            this.2.3();
         } catch (6w var2) {
            System.err.println("Problem playing audio: " + var2);
         }
      }
   }
}
