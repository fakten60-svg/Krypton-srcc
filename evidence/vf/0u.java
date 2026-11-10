public class 0u extends 03 {
   protected int 0;
   protected float 1;
   protected float 8;
   protected float 4;

   public _u/* $VF was: 0u*/(int var1) {
      super(var1);
   }

   @Override
   public void _/* $VF was: 1*/(5o var1, 1e var2, 3r var3) {
      super.1(var1, var2, var3);
   }

   @Override
   public void _/* $VF was: 6*/(5o var1, 3r var2) {
      if (this.8g != 0) {
         this.7 = var1.0(2);
         this.0 = var1.0(2);
         if (var2 != null) {
            var2.8(this.7, 2);
            var2.8(this.0, 2);
         }
      }
   }

   @Override
   public void _/* $VF was: 4*/(5o var1, 1e var2) {
      if (this.8g != 0) {
         super.4(var1, var2);
         switch (this.0) {
            case 0:
               this.1 = 3[var1.0(6)];
               this.8 = 3[var1.0(6)];
               this.4 = 3[var1.0(6)];
               break;
            case 1:
               this.1 = this.8 = 3[var1.0(6)];
               this.4 = 3[var1.0(6)];
               break;
            case 2:
               this.1 = this.8 = this.4 = 3[var1.0(6)];
               break;
            case 3:
               this.1 = 3[var1.0(6)];
               this.8 = this.4 = 3[var1.0(6)];
         }
      }
   }

   @Override
   public boolean _/* $VF was: 7*/(5o var1) {
      return super.7(var1);
   }

   @Override
   public boolean _/* $VF was: 5*/(int var1, 97 var2, 97 var3) {
      if (this.8g != 0) {
         float var4 = this.8j[this.8q];
         if (this.8d[0] == null) {
            var4 = (var4 + this.9[0]) * this.2[0];
         }

         if (var1 == 0) {
            float var9;
            if (this.6 <= 4) {
               var4 *= this.8E;
               var9 = var4 * this.1;
            } else if (this.6 <= 8) {
               var4 *= this.8a;
               var9 = var4 * this.8;
            } else {
               var4 *= this.8m;
               var9 = var4 * this.4;
            }

            var2.6(var4, this.8c);
            var3.6(var9, this.8c);
         } else if (var1 == 1) {
            if (this.6 <= 4) {
               var4 *= this.8E;
            } else if (this.6 <= 8) {
               var4 *= this.8a;
            } else {
               var4 *= this.8m;
            }

            var2.6(var4, this.8c);
         } else {
            if (this.6 <= 4) {
               var4 *= this.1;
            } else if (this.6 <= 8) {
               var4 *= this.8;
            } else {
               var4 *= this.4;
            }

            var2.6(var4, this.8c);
         }
      }

      return ++this.8q == 3;
   }
}
