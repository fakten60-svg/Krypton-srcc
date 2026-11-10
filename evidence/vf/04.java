import java.io.InputStream;

public class 04 {
   private 5o 7;
   private 3i 1;
   private 1I 0;
   private boolean 6 = false;
   private boolean 8 = false;
   private int 3 = 0;
   private 2M 4;

   public _4/* $VF was: 04*/(InputStream var1) throws 6w {
      this(var1, null);
   }

   public _4/* $VF was: 04*/(InputStream var1, 1I var2) throws 6w {
      this.7 = new 5o(var1);
      if (var2 != null) {
         this.0 = var2;
      } else {
         this.0 = 9L.0().8();
      }

      this.0.1(this.1 = new 3i());
   }

   public void _/* $VF was: 3*/() throws 6w {
      this.7(Integer.MAX_VALUE);
   }

   public boolean _/* $VF was: 7*/(int var1) throws 6w {
      boolean var2 = true;
      if (this.4 != null) {
         this.4.7(this.3(0O.2));
      }

      while (var1-- > 0 && var2) {
         var2 = this.1();
      }

      1I var3 = this.0;
      if (var3 != null) {
         var3.2();
         synchronized (this) {
            this.8 = !this.6;
            this.1();
         }

         if (this.4 != null) {
            this.4.0(this.7(var3, 0O.1));
         }
      }

      return var2;
   }

   public synchronized void _/* $VF was: 1*/() {
      1I var1 = this.0;
      if (var1 != null) {
         this.6 = true;
         this.0 = null;
         var1.4();
         this.3 = var1.6();

         try {
            this.7.8();
         } catch (6R var3) {
         }
      }
   }

   protected boolean _/* $VF was: 1*/() throws 6w {
      try {
         1I var1 = this.0;
         if (var1 == null) {
            return false;
         } else {
            1e var2 = this.7.3();
            if (var2 == null) {
               return false;
            } else {
               0v var3 = (0v)this.1.4(var2, this.7);
               synchronized (this) {
                  var1 = this.0;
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

   protected boolean _/* $VF was: 3*/() throws 6w {
      1e var1 = this.7.3();
      if (var1 == null) {
         return false;
      } else {
         this.7.5();
         return true;
      }
   }

   public boolean _/* $VF was: 1*/(int var1, int var2) throws 6w {
      boolean var3 = true;
      int var4 = var1;

      while (var4-- > 0 && var3) {
         var3 = this.3();
      }

      return this.7(var2 - var1);
   }

   private 0O _/* $VF was: 3*/(int var1) {
      return this.7(this.0, var1);
   }

   private 0O _/* $VF was: 7*/(1I var1, int var2) {
      return new 0O(this, var2, var1.6());
   }

   public void _/* $VF was: 7*/(2M var1) {
      this.4 = var1;
   }

   public 2M _/* $VF was: 0*/() {
      return this.4;
   }

   public void _/* $VF was: 2*/() {
      this.4.0(this.3(0O.1));
      this.1();
   }
}
