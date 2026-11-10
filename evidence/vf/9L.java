import java.util.Enumeration;
import java.util.Hashtable;

public class 9L extends 9G {
   private static 9L 9 = null;
   protected Hashtable 1 = new Hashtable();

   public static synchronized 9L _/* $VF was: 0*/() {
      if (9 == null) {
         9 = new 9L();
         9.1();
      }

      return 9;
   }

   public void _/* $VF was: 2*/(9G var1) {
      this.1.put(var1.getClass(), var1);
   }

   public void _/* $VF was: 3*/(Class var1) {
      this.1.remove(var1);
   }

   public void _/* $VF was: 4*/(9G var1) {
      this.1.remove(var1.getClass());
   }

   @Override
   public 1I _/* $VF was: 8*/() throws 6w {
      1I var1 = null;
      9G[] var2 = this.9();
      if (var2 == null) {
         throw new 6w(this + ": no factories registered");
      } else {
         6w var3 = null;

         for (int var4 = 0; var1 == null && var4 < var2.length; var4++) {
            try {
               var1 = var2[var4].8();
            } catch (6w var6) {
               var3 = var6;
            }
         }

         if (var1 == null && var3 != null) {
            throw new 6w("Cannot create AudioDevice", var3);
         } else {
            return var1;
         }
      }
   }

   protected 9G[] _/* $VF was: 9*/() {
      9G[] var1 = null;
      synchronized (this.1) {
         int var3 = this.1.size();
         if (var3 != 0) {
            var1 = new 9G[var3];
            int var4 = 0;
            Enumeration var5 = this.1.elements();

            while (var5.hasMoreElements()) {
               9G var6 = (9G)var5.nextElement();
               var1[var4++] = var6;
            }
         }

         return var1;
      }
   }

   protected void _/* $VF was: 1*/() {
      this.2(new 9r());
   }
}
