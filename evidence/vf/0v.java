public class 0v extends 0k {
   private short[] 5 = new short[2304];
   private int[] 4 = new int[2];
   private int 7;
   private int 0;

   public _v/* $VF was: 0v*/(int var1, int var2) {
      this.7 = var2;
      this.0 = var1;

      for (int var3 = 0; var3 < var2; var3++) {
         this.4[var3] = (short)var3;
      }
   }

   public int _/* $VF was: 4*/() {
      return this.7;
   }

   public int _/* $VF was: 0*/() {
      return this.0;
   }

   public short[] _/* $VF was: 6*/() {
      return this.5;
   }

   public int _/* $VF was: 9*/() {
      return this.4[0];
   }

   @Override
   public void _/* $VF was: 9*/(int var1, short var2) {
      this.5[this.4[var1]] = var2;
      this.4[var1] = this.4[var1] + this.7;
   }

   @Override
   public void _/* $VF was: 3*/(int var1, float[] var2) {
      int var3 = this.4[var1];

      for (int var6 = 0; var6 < 32; var3 += this.7) {
         float var5 = var2[var6++];
         var5 = var5 > 32767.0F ? 32767.0F : (var5 < -32767.0F ? -32767.0F : var5);
         short var4 = (short)var5;
         this.5[var3] = var4;
      }

      this.4[var1] = var3;
   }

   @Override
   public void _/* $VF was: 2*/(int var1) {
   }

   @Override
   public void _/* $VF was: 1*/() {
   }

   @Override
   public void _/* $VF was: 6*/() {
      for (int var1 = 0; var1 < this.7; var1++) {
         this.4[var1] = (short)var1;
      }
   }

   @Override
   public void _/* $VF was: 4*/() {
   }
}
