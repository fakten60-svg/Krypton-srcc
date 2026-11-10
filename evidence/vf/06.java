public class 06 extends 0b {
   public static final float[] 8 = new float[]{
      0.0F,
      0.6666667F,
      0.2857143F,
      0.13333334F,
      0.06451613F,
      0.031746034F,
      0.015748031F,
      0.007843138F,
      0.0039138943F,
      0.0019550342F,
      9.770396E-4F,
      4.884005E-4F,
      2.4417043E-4F,
      1.2207776E-4F,
      6.103702E-5F
   };
   public static final float[] 4 = new float[]{
      0.0F,
      -0.6666667F,
      -0.8571429F,
      -0.9333334F,
      -0.9677419F,
      -0.98412704F,
      -0.992126F,
      -0.9960785F,
      -0.99804306F,
      -0.9990225F,
      -0.9995115F,
      -0.99975586F,
      -0.9998779F,
      -0.99993896F,
      -0.9999695F
   };
   protected int 7;
   protected int 9;
   protected int 2;
   protected float 6;
   protected int 5;
   protected float 6V;
   protected float 1;
   protected float 0;

   public _6/* $VF was: 06*/(int var1) {
      this.7 = var1;
      this.9 = 0;
   }

   @Override
   public void _/* $VF was: 1*/(5o var1, 1e var2, 3r var3) throws 6O {
      if ((this.2 = var1.0(4)) == 15) {
         throw new 6O(514, null);
      } else {
         if (var3 != null) {
            var3.8(this.2, 4);
         }

         if (this.2 != 0) {
            this.5 = this.2 + 1;
            this.1 = 8[this.2];
            this.0 = 4[this.2];
         }
      }
   }

   @Override
   public void _/* $VF was: 4*/(5o var1, 1e var2) {
      if (this.2 != 0) {
         this.6 = 3[var1.0(6)];
      }
   }

   @Override
   public boolean _/* $VF was: 7*/(5o var1) {
      if (this.2 != 0) {
         this.6V = var1.0(this.5);
      }

      if (++this.9 == 12) {
         this.9 = 0;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean _/* $VF was: 5*/(int var1, 97 var2, 97 var3) {
      if (this.2 != 0 && var1 != 2) {
         float var4 = (this.6V * this.1 + this.0) * this.6;
         var2.6(var4, this.7);
      }

      return true;
   }
}
