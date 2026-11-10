import java.io.InputStream;

public class 9 {
   private int 4 = 0;
   private 5o 7;
   private 3i 6;
   private 1I 8;
   private boolean 5 = false;
   private boolean 2 = false;
   private int 0 = 0;

   public _/* $VF was: 9*/(InputStream var1) throws 6w {
      this(var1, null);
   }

   public _/* $VF was: 9*/(InputStream var1, 1I var2) throws 6w {
      this.7 = new 5o(var1);
      this.6 = new 3i();
      if (var2 != null) {
         this.8 = var2;
      } else {
         9L var3 = 9L.0();
         this.8 = var3.8();
      }

      this.8.1(this.6);
   }

   public void _/* $VF was: 3*/() throws 6w {
      this.6(Integer.MAX_VALUE);
   }

   public boolean _/* $VF was: 6*/(int var1) throws 6w {
      boolean var2 = true;

      while (var1-- > 0 && var2) {
         var2 = this.5();
      }

      if (!var2) {
         1I var3 = this.8;
         if (var3 != null) {
            var3.2();
            synchronized (this) {
               this.2 = !this.5;
               this.0();
            }
         }
      }

      return var2;
   }

   public synchronized void _/* $VF was: 0*/() {
      1I var1 = this.8;
      if (var1 != null) {
         this.5 = true;
         this.8 = null;
         var1.4();
         this.0 = var1.6();

         try {
            this.7.8();
         } catch (6R var3) {
         }
      }
   }

   public synchronized boolean _/* $VF was: 6*/() {
      return this.2;
   }

   public int _/* $VF was: 0*/() {
      int var1 = this.0;
      1I var2 = this.8;
      if (var2 != null) {
         var1 = var2.6();
      }

      return var1;
   }

   protected boolean _/* $VF was: 5*/() throws 6w {
      try {
         1I var1 = this.8;
         if (var1 == null) {
            return false;
         } else {
            1e var2 = this.7.3();
            if (var2 == null) {
               return false;
            } else {
               0v var3 = (0v)this.6.4(var2, this.7);
               synchronized (this) {
                  var1 = this.8;
                  if (var1 != null) {
                     var1.9(var3.6(), 0, var3.9());
                  }
               }

               this.7.5();
               return true;
            }
         }
      } catch (RuntimeException var7) {
         throw new 6w("Exception decoding audio frame", var7);
      }
   }
}
