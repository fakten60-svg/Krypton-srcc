public class 0_ extends 0k {
   private short[] 4;
   private short[] 5;
   private int 3;
   private 7g 1;
   short[] 8 = new short[2];

   public __/* $VF was: 0_*/(int var1, int var2, String var3) {
      if (var3 == null) {
         throw new NullPointerException("FileName");
      } else {
         this.4 = new short[2304];
         this.5 = new short[2];
         this.3 = var1;

         for (int var4 = 0; var4 < var1; var4++) {
            this.5[var4] = (short)var4;
         }

         this.1 = new 7g();
         int var5 = this.1.9(var3, var2, (short)16, (short)this.3);
      }
   }

   @Override
   public void _/* $VF was: 9*/(int var1, short var2) {
      this.4[this.5[var1]] = var2;
      this.5[var1] = (short)(this.5[var1] + this.3);
   }

   @Override
   public void _/* $VF was: 2*/(int var1) {
      boolean var2 = false;
      int var3 = 0;
      var3 = this.1.4(this.4, this.5[0]);

      for (int var4 = 0; var4 < this.3; var4++) {
         this.5[var4] = (short)var4;
      }
   }

   @Override
   public void _/* $VF was: 1*/() {
      this.1.6();
   }

   @Override
   public void _/* $VF was: 6*/() {
   }

   @Override
   public void _/* $VF was: 4*/() {
   }
}
