public class 0N extends 03 {
   protected int 8;
   protected int 4;
   protected float 8a;
   protected float 8E;
   protected float 8m;
   protected int[] 8N = new int[]{0};
   protected float[] 9 = new float[]{0.0F};
   protected float[] 8j;
   protected float[] 8D = new float[]{0.0F};
   protected float[] 2 = new float[]{0.0F};

   public _N/* $VF was: 0N*/(int var1) {
      super(var1);
      this.8j = new float[3];
   }

   @Override
   public void _/* $VF was: 1*/(5o var1, 1e var2, 3r var3) {
      int var4 = this.0(var2);
      this.8g = var1.0(var4);
      this.8 = var1.0(var4);
      if (var3 != null) {
         var3.8(this.8g, var4);
         var3.8(this.8, var4);
      }
   }

   @Override
   public void _/* $VF was: 6*/(5o var1, 3r var2) {
      if (this.8g != 0) {
         this.7 = var1.0(2);
         if (var2 != null) {
            var2.8(this.7, 2);
         }
      }

      if (this.8 != 0) {
         this.4 = var1.0(2);
         if (var2 != null) {
            var2.8(this.4, 2);
         }
      }
   }

   @Override
   public void _/* $VF was: 4*/(5o var1, 1e var2) {
      super.4(var1, var2);
      if (this.8 != 0) {
         switch (this.4) {
            case 0:
               this.8a = 3[var1.0(6)];
               this.8E = 3[var1.0(6)];
               this.8m = 3[var1.0(6)];
               break;
            case 1:
               this.8a = this.8E = 3[var1.0(6)];
               this.8m = 3[var1.0(6)];
               break;
            case 2:
               this.8a = this.8E = this.8m = 3[var1.0(6)];
               break;
            case 3:
               this.8a = 3[var1.0(6)];
               this.8E = this.8m = 3[var1.0(6)];
         }

         this.3(var2, this.8, 1, this.9, this.8N, this.8D, this.2);
      }
   }

   @Override
   public boolean _/* $VF was: 7*/(5o var1) {
      boolean var2 = super.7(var1);
      if (this.8 != 0) {
         if (this.8d[1] != null) {
            int var3 = var1.0(this.8N[0]);
            var3 += var3 << 1;
            float[] var4 = this.8j;
            float[] var5 = this.8d[1];
            int var6 = 0;
            var4[var6] = var5[var3];
            int var7 = var3 + 1;
            var4[++var6] = var5[var7];
            var7++;
            var4[++var6] = var5[var7];
         } else {
            this.8j[0] = (float)(var1.0(this.8N[0]) * this.9[0] - 1.0);
            this.8j[1] = (float)(var1.0(this.8N[0]) * this.9[0] - 1.0);
            this.8j[2] = (float)(var1.0(this.8N[0]) * this.9[0] - 1.0);
         }
      }

      return var2;
   }

   @Override
   public boolean _/* $VF was: 5*/(int var1, 97 var2, 97 var3) {
      boolean var4 = super.5(var1, var2, var3);
      if (this.8 != 0 && var1 != 1) {
         float var5 = this.8j[this.8q - 1];
         if (this.8d[1] == null) {
            var5 = (var5 + this.2[0]) * this.8D[0];
         }

         if (this.6 <= 4) {
            var5 *= this.8a;
         } else if (this.6 <= 8) {
            var5 *= this.8E;
         } else {
            var5 *= this.8m;
         }

         if (var1 == 0) {
            var3.6(var5, this.8c);
         } else {
            var2.6(var5, this.8c);
         }
      }

      return var4;
   }
}
