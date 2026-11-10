public class 7g extends 7p {
   public static final int 2 = 2;
   private 3n 7;
   private 0I 0;
   private long 9 = 0L;
   private int 3 = 0;

   public _g/* $VF was: 7g*/() {
      this.0 = new 0I(this);
      this.7 = new 3n(this);
      this.0.8 = 2("data");
      this.0.5 = 0;
      this.3 = 0;
   }

   public int _/* $VF was: 9*/(String var1, int var2, short var3, short var4) {
      if (var1 != null && (var3 == 8 || var3 == 16) && var4 >= 1 && var4 <= 2) {
         this.7.9.3(var2, var3, var4);
         int var5 = this.7(var1, 1);
         if (var5 == 0) {
            byte[] var6 = new byte[]{87, 65, 86, 69};
            var5 = this.6(var6, 4);
            if (var5 == 0) {
               var5 = this.6(this.7.0, 8);
               var5 = this.0(this.7.9.4, 2);
               var5 = this.0(this.7.9.7, 2);
               var5 = this.6(this.7.9.8, 4);
               var5 = this.6(this.7.9.6, 4);
               var5 = this.0(this.7.9.1, 2);
               var5 = this.0(this.7.9.0, 2);
               if (var5 == 0) {
                  this.9 = this.7();
                  var5 = this.6(this.0, 8);
               }
            }
         }

         return var5;
      } else {
         return 4;
      }
   }

   public int _/* $VF was: 4*/(short[] var1, int var2) {
      int var3 = var2 * 2;
      this.0.5 += var3;
      return super.8(var1, var3);
   }

   @Override
   public int _/* $VF was: 6*/() {
      int var1 = 0;
      if (this.8 == 1) {
         var1 = this.1(this.9, this.0, 8);
      }

      if (var1 == 0) {
         var1 = super.6();
      }

      return var1;
   }

   public int _/* $VF was: 2*/() {
      return this.7.9.8;
   }

   public short _/* $VF was: 0*/() {
      return this.7.9.0;
   }

   public short _/* $VF was: 6*/() {
      return this.7.9.7;
   }

   public int _/* $VF was: 5*/() {
      return this.3;
   }

   public int _/* $VF was: 4*/(String var1, 7g var2) {
      return this.9(var1, var2.2(), var2.0(), var2.6());
   }

   @Override
   public long _/* $VF was: 7*/() {
      return super.7();
   }
}
