public abstract class 0k {
   public static final int 7 = 2304;
   public static final int 6 = 2;

   public abstract void _/* $VF was: 9*/(int var1, short var2);

   public void _/* $VF was: 3*/(int var1, float[] var2) {
      int var4 = 0;

      while (var4 < 32) {
         short var3 = this.6(var2[var4++]);
         this.9(var1, var3);
      }
   }

   private final short _/* $VF was: 6*/(float var1) {
      return var1 > 32767.0F ? 32767 : (var1 < -32768.0F ? -32768 : (short)var1);
   }

   public abstract void _/* $VF was: 2*/(int var1);

   public abstract void _/* $VF was: 1*/();

   public abstract void _/* $VF was: 6*/();

   public abstract void _/* $VF was: 4*/();
}
