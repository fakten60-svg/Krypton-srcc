public class 3i implements 77 {
   private static final 9P 1 = new 9P();
   private 0k 7;
   private 97 5;
   private 97 6;
   private 75 2;
   private 6U 0;
   private 6t 2q;
   private int 4;
   private int 8;
   private 7K 9 = new 7K();
   private 9P 20;
   private boolean 3;

   public _i/* $VF was: 3i*/() {
      this(null);
   }

   public _i/* $VF was: 3i*/(9P var1) {
      if (var1 == null) {
         var1 = 1;
      }

      this.20 = var1;
      7K var2 = this.20.5();
      if (var2 != null) {
         this.9.7(var2);
      }
   }

   public static 9P _/* $VF was: 2*/() {
      return (9P)1.clone();
   }

   public void _/* $VF was: 5*/(7K var1) {
      if (var1 == null) {
         var1 = 7K.0;
      }

      this.9.7(var1);
      float[] var2 = this.9.3();
      if (this.5 != null) {
         this.5.0(var2);
      }

      if (this.6 != null) {
         this.6.0(var2);
      }
   }

   public 0k _/* $VF was: 4*/(1e var1, 5o var2) throws 6O {
      if (!this.3) {
         this.3(var1);
      }

      int var3 = var1.9();
      this.7.6();
      9M var4 = this.0(var1, var2, var3);
      var4.5();
      this.7.2(1);
      return this.7;
   }

   public void _/* $VF was: 8*/(0k var1) {
      this.7 = var1;
   }

   public int _/* $VF was: 5*/() {
      return this.4;
   }

   public int _/* $VF was: 3*/() {
      return this.8;
   }

   public int _/* $VF was: 2*/() {
      return 2304;
   }

   protected 6O _/* $VF was: 4*/(int var1) {
      return new 6O(var1, null);
   }

   protected 6O _/* $VF was: 4*/(int var1, Throwable var2) {
      return new 6O(var1, var2);
   }

   protected 9M _/* $VF was: 0*/(1e var1, 5o var2, int var3) throws 6O {
      Object var4 = null;
      switch (var3) {
         case 1:
            if (this.2q == null) {
               this.2q = new 6t();
               this.2q.5(var2, var1, this.5, this.6, this.7, 0);
            }

            var4 = this.2q;
            break;
         case 2:
            if (this.0 == null) {
               this.0 = new 6U();
               this.0.5(var2, var1, this.5, this.6, this.7, 0);
            }

            var4 = this.0;
            break;
         case 3:
            if (this.2 == null) {
               this.2 = new 75(var2, var1, this.5, this.6, this.7, 0);
            }

            var4 = this.2;
      }

      if (var4 == null) {
         throw this.4(513, null);
      } else {
         return (9M)var4;
      }
   }

   private void _/* $VF was: 3*/(1e var1) throws 6O {
      float var2 = 32700.0F;
      int var3 = var1.6();
      int var4 = var1.9();
      int var5 = var3 == 3 ? 1 : 2;
      if (this.7 == null) {
         this.7 = new 0v(var1.8(), var5);
      }

      float[] var6 = this.9.3();
      this.5 = new 97(0, var2, var6);
      if (var5 == 2) {
         this.6 = new 97(1, var2, var6);
      }

      this.8 = var5;
      this.4 = var1.8();
      this.3 = true;
   }
}
