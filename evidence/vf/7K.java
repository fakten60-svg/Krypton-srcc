public class 7K {
   public static final float 8 = Float.NEGATIVE_INFINITY;
   public static final 7K 0 = new 7K();
   private static final int 4 = 32;
   private final float[] 9 = new float[32];

   public _K/* $VF was: 7K*/() {
   }

   public _K/* $VF was: 7K*/(float[] var1) {
      this.7(var1);
   }

   public _K/* $VF was: 7K*/(99 var1) {
      this.0(var1);
   }

   public void _/* $VF was: 7*/(float[] var1) {
      this.6();
      int var2 = var1.length > 32 ? 32 : var1.length;

      for (int var3 = 0; var3 < var2; var3++) {
         this.9[var3] = this.6(var1[var3]);
      }
   }

   public void _/* $VF was: 0*/(99 var1) {
      this.6();
      byte var2 = 32;

      for (int var3 = 0; var3 < var2; var3++) {
         this.9[var3] = this.6(var1.3(var3));
      }
   }

   public void _/* $VF was: 7*/(7K var1) {
      if (var1 != this) {
         this.7(var1.9);
      }
   }

   public void _/* $VF was: 6*/() {
      for (int var1 = 0; var1 < 32; var1++) {
         this.9[var1] = 0.0F;
      }
   }

   public int _/* $VF was: 7*/() {
      return this.9.length;
   }

   public float _/* $VF was: 1*/(int var1, float var2) {
      float var3 = 0.0F;
      if (var1 >= 0 && var1 < 32) {
         var3 = this.9[var1];
         this.9[var1] = this.6(var2);
      }

      return var3;
   }

   public float _/* $VF was: 6*/(int var1) {
      float var2 = 0.0F;
      if (var1 >= 0 && var1 < 32) {
         var2 = this.9[var1];
      }

      return var2;
   }

   private float _/* $VF was: 6*/(float var1) {
      if (var1 == Float.NEGATIVE_INFINITY) {
         return var1;
      } else if (var1 > 1.0F) {
         return 1.0F;
      } else {
         return var1 < -1.0F ? -1.0F : var1;
      }
   }

   float[] _/* $VF was: 3*/() {
      float[] var1 = new float[32];
      int var2 = 0;

      for (byte var3 = 32; var2 < var3; var2++) {
         var1[var2] = this.7(this.9[var2]);
      }

      return var1;
   }

   float _/* $VF was: 7*/(float var1) {
      return var1 == Float.NEGATIVE_INFINITY ? 0.0F : (float)Math.pow(2.0, var1);
   }
}
