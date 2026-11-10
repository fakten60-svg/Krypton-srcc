public class 0c extends 06 {
   protected int 9;
   protected float 01;
   protected int 0V;
   protected float 6V;
   protected float 0e;
   protected float 0x;

   public _c/* $VF was: 0c*/(int var1) {
      super(var1);
   }

   @Override
   public void _/* $VF was: 1*/(5o var1, 1e var2, 3r var3) throws 6O {
      this.2 = var1.0(4);
      this.9 = var1.0(4);
      if (var3 != null) {
         var3.8(this.2, 4);
         var3.8(this.9, 4);
      }

      if (this.2 != 0) {
         this.5 = this.2 + 1;
         this.1 = 8[this.2];
         this.0 = 4[this.2];
      }

      if (this.9 != 0) {
         this.0V = this.9 + 1;
         this.0e = 8[this.9];
         this.0x = 4[this.9];
      }
   }

   @Override
   public void _/* $VF was: 4*/(5o var1, 1e var2) {
      if (this.2 != 0) {
         this.6 = 3[var1.0(6)];
      }

      if (this.9 != 0) {
         this.01 = 3[var1.0(6)];
      }
   }

   @Override
   public boolean _/* $VF was: 7*/(5o var1) {
      boolean var2 = super.7(var1);
      if (this.9 != 0) {
         this.6V = var1.0(this.0V);
      }

      return var2;
   }

   @Override
   public boolean _/* $VF was: 5*/(int var1, 97 var2, 97 var3) {
      super.5(var1, var2, var3);
      if (this.9 != 0 && var1 != 1) {
         float var4 = (this.6V * this.0e + this.0x) * this.01;
         if (var1 == 0) {
            var3.6(var4, this.7);
         } else {
            var2.6(var4, this.7);
         }
      }

      return true;
   }
}
